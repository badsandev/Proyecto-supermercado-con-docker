package com.prueba.ejerciciosupermercado.controller;

import com.prueba.ejerciciosupermercado.dto.ProductoDTO;
import com.prueba.ejerciciosupermercado.dto.ProductoRankingDTO;
import com.prueba.ejerciciosupermercado.service.IProductoService;
import com.prueba.ejerciciosupermercado.service.ProductoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {


    private IProductoService productoService;

    public ProductoController(IProductoService productoService) {
        this.productoService = productoService;
    }
    @GetMapping
    public ResponseEntity<List<ProductoDTO>> traerProductos() {
        return ResponseEntity.ok(productoService.traerProductos());
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> crearProducto(@RequestBody ProductoDTO productoDTO) {
       ProductoDTO creado =  productoService.crearProdcutos(productoDTO);

       return ResponseEntity.created(URI.create("/api/productos"+creado.getId())).body(creado);


    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizarProducto(@PathVariable Long id, @RequestBody ProductoDTO productoDTO) {

        return ResponseEntity.ok(productoService.actualizarSucursal(id, productoDTO));

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> traerProductoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.traerProductoPorId(id));
    }







}
