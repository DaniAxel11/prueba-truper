package com.dagm.testing.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Entity
@Table(name = "PRODUCTOS")
@ToString
public class Producto {
    @Id
    @GeneratedValue
    @Column(name = "PRODUCTO_ID", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ORDEN_ID")
    private Ordenes orden;

    @Lob
    @Column(name = "CODIGO")
    private String codigo;

    @Lob
    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "PRECIO")
    private Double precio;

}