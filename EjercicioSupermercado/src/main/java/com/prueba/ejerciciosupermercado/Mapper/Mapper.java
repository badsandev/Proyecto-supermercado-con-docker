package com.prueba.ejerciciosupermercado.Mapper;

import com.prueba.ejerciciosupermercado.dto.DetalleVentaDTO;
import com.prueba.ejerciciosupermercado.dto.ProductoDTO;
import com.prueba.ejerciciosupermercado.dto.SucursalDTO;
import com.prueba.ejerciciosupermercado.dto.VentaDTO;
import com.prueba.ejerciciosupermercado.model.Producto;
import com.prueba.ejerciciosupermercado.model.Sucursal;
import com.prueba.ejerciciosupermercado.model.Venta;

import java.util.stream.Collectors;

public class Mapper {

    public static ProductoDTO toProductoDTO(Producto producto) {

        if(producto==null){
            return null;
        }

        return ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .categoria(producto.getCategoria())
                .precio(producto.getPrecio())
                .cantidad(producto.getCantidad())
                .build();



    }

    public static SucursalDTO toSucursalDTO(Sucursal sucursal) {
        if(sucursal==null){
            return null;
        }

        return SucursalDTO.builder()
                .id(sucursal.getId())
                .nombre(sucursal.getNombre())
                .direccion(sucursal.getDireccion())
                .build();

    }



    public static VentaDTO toVentaDTO(Venta venta) {
        if(venta==null){
            return null;
        }

        var detalle = venta.getDetalle().stream().map(det->
                DetalleVentaDTO.builder()
                        .id(det.getId())
                        .nombreProd(det.getProducto().getNombre())
                        .cantidadPro(det.getCantProd())
                        .precio(det.getPrecio())
                        .idProducto(det.getProducto().getId())
                        .subtotal(det.getPrecio() * det.getCantProd())
                        .build()).collect(Collectors.toList());

        var total = detalle.stream().map(DetalleVentaDTO::getSubtotal)
                .reduce(0.0,Double::sum);

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .idSucursal(venta.getSucursal().getId())
                .estado(venta.getEstado())
                .detalle(detalle)
                .total(total)
                .build();



    }




}
