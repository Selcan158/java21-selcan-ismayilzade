package az.developia.SelcanCarProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import az.developia.SelcanCarProject.entity.CarEntity;
import az.developia.SelcanCarProject.repository.CarRepository;
import az.developia.SelcanCarProject.request.CarAddRequest;
import az.developia.SelcanCarProject.request.CarUpdateRequest;


@Service
public class CarService {

    @Autowired
    private CarRepository repository;

    public void add(CarAddRequest req) {
        CarEntity en = new CarEntity();
        en.setBrand(req.getBrand());
        en.setModel(req.getModel());
        en.setPrice(req.getPrice());
        repository.save(en);
    }

    public void update(CarUpdateRequest req) {
        Long id = req.getId();
        CarEntity en = repository.findById(id).get();
        en.setBrand(req.getBrand());
        en.setModel(req.getModel());
        en.setPrice(req.getPrice());
        repository.save(en);
    }

    public List<CarEntity> findAll() {
        return repository.findAll();
    }

    public CarEntity findById(Long id) {
        return repository.findById(id).get();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
