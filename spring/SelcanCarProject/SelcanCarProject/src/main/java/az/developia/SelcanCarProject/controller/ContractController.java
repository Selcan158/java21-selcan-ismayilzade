package az.developia.SelcanCarProject.controller;

import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import az.developia.SelcanCarProject.request.CarContractAddRequest;
import az.developia.SelcanCarProject.response.ContractResponse;
import az.developia.SelcanCarProject.service.ContractService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/contracts")
public class ContractController {

    private final ContractService service;

    public ContractController(ContractService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADD_CAR_CONTRACT')")
    public ResponseEntity<ContractResponse> add(@Valid @RequestBody CarContractAddRequest req) {
        ContractResponse created = service.add(req);
        return ResponseEntity.created(URI.create("/contracts/" + created.getId())).body(created);
    }
}
