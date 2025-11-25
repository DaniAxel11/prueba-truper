package com.dagm.testing.infrastructure.persistence.order;

import com.dagm.testing.domain.model.Ordenes;
import com.dagm.testing.domain.repository.OrdenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class JpaOrdenRepository implements OrdenRepository {

    private final SpringDataOrdenRepository repository;

    @Override
    public Ordenes save(Ordenes ordenes) {
        return repository.save(ordenes);
    }

}
