package com.prueba.ejerciciosupermercado.service;

import com.prueba.ejerciciosupermercado.dto.ProductoRankingDTO;
import com.prueba.ejerciciosupermercado.dto.SucursalDTO;
import com.prueba.ejerciciosupermercado.dto.VentaDTO;
import com.prueba.ejerciciosupermercado.model.Sucursal;
import com.prueba.ejerciciosupermercado.model.Venta;

import java.util.List;

public interface IVentaService {


    List<VentaDTO> traerVentas();
    VentaDTO crearVenta(VentaDTO venta);
    VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO);
    void eliminarVenta(Long id);
    VentaDTO obtenerVentaPorId(Long id);
    ProductoRankingDTO productoMasVendidoPorStream();



}
