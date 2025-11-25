package com.dagm.testing.infrastructure.persistence.product;

import com.dagm.testing.domain.model.Producto;
import com.dagm.testing.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class JpaProductoRepository implements ProductoRepository {

    private final SpringDataProductRepository repository;

    @Override
    public Producto save(Producto producto) {
        return repository.save(producto);
    }
}
