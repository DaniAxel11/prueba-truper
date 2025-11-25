package com.dagm.testing.application.mapper;

import com.dagm.testing.application.dto.ProductoDto;
import com.dagm.testing.domain.model.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    ProductoDto toDto(Producto entity);

    Producto toEntity(ProductoDto dto);
}