package com.dagm.testing.infrastructure.persistence.product;

import com.dagm.testing.domain.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataProductRepository extends JpaRepository<Producto, Integer> {
}
