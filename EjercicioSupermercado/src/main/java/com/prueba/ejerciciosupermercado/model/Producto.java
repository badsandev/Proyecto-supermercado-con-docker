package com.prueba.ejerciciosupermercado.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Builder
@Entity
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String categoria;
    private Double precio;
    private Integer cantidad;

    @OneToMany(mappedBy = "producto")  // "producto" es el nombre del atributo en la clase DetalleVenta
    private List<DetalleVenta> detalleVentas = new ArrayList<>();



}
