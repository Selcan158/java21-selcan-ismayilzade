package az.developia.SelcanCarProject.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import az.developia.SelcanCarProject.entity.CarEntity;
import az.developia.SelcanCarProject.request.CarAddRequest;
import az.developia.SelcanCarProject.request.CarUpdateRequest;
import az.developia.SelcanCarProject.response.CarResponse;

@Component
public class CarMapper {

    private final ModelMapper m;

    @Autowired
    public CarMapper(ModelMapper m) {
        this.m = m;
    }

    public CarEntity toEntity(CarAddRequest req) {
        return m.map(req, CarEntity.class);
    }

    public void updateEntity(CarUpdateRequest req, CarEntity e) {
        m.map(req, e);
    }

    public CarResponse toResponse(CarEntity e) {
        return m.map(e, CarResponse.class);
    }
}
