package com.dagm.testing.application.dto;

import lombok.Data;

@Data
public class ProductoDto {
    private Integer id;
    private OrdenDto orden;
    private String codigo;
    private String description;
    private Double precio;
}