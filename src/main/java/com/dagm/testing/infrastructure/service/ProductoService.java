package com.dagm.testing.infrastructure.service;

import com.dagm.testing.application.dto.OrdenDto;
import com.dagm.testing.application.dto.ProductoDto;
import com.dagm.testing.application.mapper.ProductoMapper;
import com.dagm.testing.application.mapper.SucursalMapper;
import com.dagm.testing.infrastructure.persistence.product.JpaProductoRepository;
import com.dagm.testing.infrastructure.persistence.sucursal.JpaSucursalRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductoService {

    private final JpaSucursalRepository jpaSucursalRepository;
    private final JpaProductoRepository jpaProductoRepository;
    private final ProductoMapper productosMapper;
    private final SucursalMapper sucursalesMapper;

    public ProductoDto save(ProductoDto productosDto) {

        log.info("productosDto={}", productosDto);


        var ordenDto = new OrdenDto();
        ordenDto.setFecha(new Date());
        ordenDto.setTotal(1L);
        ordenDto.setSucursal(sucursalesMapper.toDto(jpaSucursalRepository.getSucursalById(1)));

        log.info("ordenDto={}", ordenDto);

        productosDto.setOrden(ordenDto);
        var productosEntity = productosMapper.toEntity(productosDto);

        log.info("productosEntity={}", productosEntity);

        return productosMapper.toDto(jpaProductoRepository.save(productosEntity));
    }
}
