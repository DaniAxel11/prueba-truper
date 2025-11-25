package com.dagm.testing.infrastructure.persistence.sucursal;

import com.dagm.testing.domain.model.Sucursales;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class JpaSucursalRepository {

    private final SpringDataSucursalRepository repository;

    public Sucursales getSucursalById(Integer id) {
        return repository.findSucursalById(id);
    }

}
