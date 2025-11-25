package com.dagm.testing.application.mapper;

import com.dagm.testing.application.dto.SucursalDto;
import com.dagm.testing.domain.model.Sucursales;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SucursalMapper {

    SucursalDto toDto(Sucursales entity);

    Sucursales toEntity(SucursalDto dto);
}