package az.developia.SelcanCarProject.service;

import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import az.developia.SelcanCarProject.entity.CarEntity;
import az.developia.SelcanCarProject.mapper.CarMapper;
import az.developia.SelcanCarProject.repository.CarRepository;
import az.developia.SelcanCarProject.request.CarAddRequest;
import az.developia.SelcanCarProject.request.CarUpdateRequest;
import az.developia.SelcanCarProject.response.CarResponse;
import az.developia.SelcanCarProject.response.PageResponse;
import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class CarService {

    private final CarRepository repository;
    private final CarMapper mapper;
    private Logger logger = LoggerFactory.getLogger(CarService.class);

    public CarService(CarRepository repository, CarMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public CarResponse add(CarAddRequest req) {
        CarEntity saved = repository.save(mapper.toEntity(req));
        return mapper.toResponse(saved);
    }

    public CarResponse update(CarUpdateRequest req) {
        CarEntity e = repository.findById(req.getId())
                .orElseThrow(() -> new EntityNotFoundException("Car not found: " + req.getId()));
        mapper.updateEntity(req, e);
        return mapper.toResponse(repository.save(e));
    }

    @Transactional(readOnly = true)
    public List<CarResponse> findAll() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CarResponse findById(Long id) {
        CarEntity e = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Car not found: " + id));
        return mapper.toResponse(e);
    }

    public void deleteById(Long id) {
        Optional<CarEntity> op = repository.findById(id);
        if (op.isPresent()) {
            CarEntity carEntity = op.get();
            logger.info("Car silinir: " + carEntity);
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            logger.info("Silən user: " + username);
            repository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Car not found: " + id);
        }
    }

    @Transactional(readOnly = true)
    public PageResponse<CarResponse> searchPaged(String brand, String model, int page, int size, Sort sort) {
        String b = (brand == null || brand.isBlank()) ? "" : brand.trim();
        String m = (model == null || model.isBlank()) ? "" : model.trim();

        Pageable pageable = PageRequest.of(page, size, sort == null ? Sort.by("id").descending() : sort);
        Page<CarEntity> p = repository.findByBrandContainingIgnoreCaseAndModelContainingIgnoreCase(b, m, pageable);

        List<CarResponse> content = p.getContent().stream().map(mapper::toResponse).toList();

        return new PageResponse<>(content, p.getNumber(), p.getSize(),
                p.getTotalElements(), p.getTotalPages(), p.isFirst(), p.isLast());
    }
}
