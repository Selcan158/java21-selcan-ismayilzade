package az.developia.SelcanCarProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import az.developia.SelcanCarProject.entity.CarEntity;
import az.developia.SelcanCarProject.request.CarAddRequest;
import az.developia.SelcanCarProject.request.CarUpdateRequest;
import az.developia.SelcanCarProject.service.CarService;

@RestController
@RequestMapping(path = "/cars")
public class CarController {

    @Autowired
    private CarService service;

    // bu api yeni masin elave edir
    @PostMapping
    public void add(@RequestBody CarAddRequest req) {
        service.add(req);
    }

    // bu api masinin melumatlarini update edir
    @PutMapping
    public void update(@RequestBody CarUpdateRequest req) {
        service.update(req);
    }

    // bu api butun masinlari getirir
    @GetMapping
    public List<CarEntity> findAll() {
        return service.findAll();
    }

    @GetMapping(path = "/{id}")
    public CarEntity findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @DeleteMapping(path = "/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }
}
