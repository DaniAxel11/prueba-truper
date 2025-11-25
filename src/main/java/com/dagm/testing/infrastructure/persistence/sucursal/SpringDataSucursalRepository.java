package com.dagm.testing.infrastructure.persistence.sucursal;

import com.dagm.testing.domain.model.Sucursales;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataSucursalRepository extends JpaRepository<Sucursales, Integer> {

    Sucursales findSucursalById(Integer id);

}
