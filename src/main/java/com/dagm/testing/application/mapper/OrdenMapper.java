package com.dagm.testing.application.mapper;

import com.dagm.testing.application.dto.OrdenDto;
import com.dagm.testing.domain.model.Ordenes;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { SucursalMapper.class })
public interface OrdenMapper {

    OrdenDto toDto(Ordenes entity);

    Ordenes toEntity(OrdenDto dto);
}