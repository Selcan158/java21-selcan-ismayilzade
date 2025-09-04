package az.developia.SelcanCarProject.controller;

import java.net.URI;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import az.developia.SelcanCarProject.request.CarAddRequest;
import az.developia.SelcanCarProject.request.CarUpdateRequest;
import az.developia.SelcanCarProject.response.CarResponse;
import az.developia.SelcanCarProject.response.PageResponse;
import az.developia.SelcanCarProject.service.CarService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarService service;

    public CarController(CarService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADD_CAR')")
    public ResponseEntity<CarResponse> add(@Valid @RequestBody CarAddRequest req) {
        CarResponse created = service.add(req);
        return ResponseEntity.created(URI.create("/cars/" + created.getId())).body(created);
    }

    @PutMapping
    @PreAuthorize("hasAuthority('ROLE_UPDATE_CAR')")
    public ResponseEntity<CarResponse> update(@Valid @RequestBody CarUpdateRequest req) {
        return ResponseEntity.ok(service.update(req));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_GET_CAR_LIST')")
    public ResponseEntity<List<CarResponse>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_GET_CAR')")
    public ResponseEntity<CarResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_DELETE_CAR')")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/paged")
    @PreAuthorize("hasAuthority('ROLE_SEARCH_CAR') or hasAuthority('ROLE_GET_CAR_LIST')")
    public ResponseEntity<PageResponse<CarResponse>> pagedSearch(
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sort
    ) {
        Sort sortObj = Sort.by("id").descending();
        if (sort != null && !sort.isBlank()) {
            String[] parts = sort.split(",");
            String field = parts[0];
            boolean asc = parts.length < 2 || parts[1].equalsIgnoreCase("asc");
            sortObj = asc ? Sort.by(field).ascending() : Sort.by(field).descending();
        }
        return ResponseEntity.ok(service.searchPaged(brand, model, page, size, sortObj));
    }
}
