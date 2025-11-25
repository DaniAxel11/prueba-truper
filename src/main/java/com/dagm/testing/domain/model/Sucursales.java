package com.dagm.testing.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "SUCURSALES")
public class Sucursales {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SUCURSAL_ID", nullable = false)
    private Integer id;

    @NotNull
    @Lob
    @Column(name = "NOMBRE", nullable = false)
    private String nombre;

}