package com.prueba.ejerciciosupermercado.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleVentaDTO {

    private Long id;
    private String nombreProd;
    private Integer cantidadPro;
    private double precio;
    private double subtotal;
    private Long idProducto;


}
