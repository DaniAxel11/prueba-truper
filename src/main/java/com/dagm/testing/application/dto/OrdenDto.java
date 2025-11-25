package com.dagm.testing.application.dto;

import lombok.Data;

import java.util.Date;

@Data
public class OrdenDto {
    private Integer id;
    private SucursalDto sucursal;
    private Date fecha;
    private Long total;
}