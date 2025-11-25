package com.dagm.testing.infrastructure.persistence.order;

import com.dagm.testing.domain.model.Ordenes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataOrdenRepository extends JpaRepository<Ordenes, Integer> {
}
