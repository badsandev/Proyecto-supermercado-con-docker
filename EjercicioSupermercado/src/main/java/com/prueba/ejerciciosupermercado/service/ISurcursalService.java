package com.prueba.ejerciciosupermercado.service;

import com.prueba.ejerciciosupermercado.dto.SucursalDTO;
import com.prueba.ejerciciosupermercado.model.Sucursal;

import java.util.List;
public interface ISurcursalService {


    List<SucursalDTO> traerSucursales();
    SucursalDTO crearSucursal(SucursalDTO sucursal);
    SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursal);
    void eliminarSucursal(Long id);
    SucursalDTO traerSucursalPorId(Long id);








}
