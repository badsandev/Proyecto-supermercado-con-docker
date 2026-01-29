package com.prueba.ejerciciosupermercado.service;

import com.prueba.ejerciciosupermercado.dto.ProductoDTO;
import com.prueba.ejerciciosupermercado.dto.ProductoRankingDTO;
import com.prueba.ejerciciosupermercado.dto.SucursalDTO;
import com.prueba.ejerciciosupermercado.model.Producto;
import com.prueba.ejerciciosupermercado.model.Sucursal;

import java.util.List;

public interface IProductoService {


    List<ProductoDTO> traerProductos();
    ProductoDTO crearProdcutos(ProductoDTO producto);
    ProductoDTO actualizarSucursal(Long id, ProductoDTO productoDTO);
    void eliminarProducto(Long id);
    ProductoDTO traerProductoPorId(Long id);
    ProductoRankingDTO productoMasVendido();


}
