package com.prueba.ejerciciosupermercado.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ProductoRankingDTO {
    private Long id;
    private String nombreProducto;
    private Integer cantidad;
    private Long totalVendido;
}
