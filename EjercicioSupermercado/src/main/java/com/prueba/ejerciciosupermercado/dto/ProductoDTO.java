package com.prueba.ejerciciosupermercado.dto;

import com.prueba.ejerciciosupermercado.model.Producto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoDTO {

    private Long id;
    private String nombre;
    private String categoria;
    private Double precio;
    private Integer cantidad;


}
