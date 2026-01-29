package com.prueba.ejerciciosupermercado.controller;

import com.prueba.ejerciciosupermercado.dto.ProductoRankingDTO;
import com.prueba.ejerciciosupermercado.service.IProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estadisticas")

public class EstadisticasController {

    private IProductoService productoService;

    public EstadisticasController(IProductoService productoService) {
        this.productoService = productoService;
    }
    @GetMapping("/producto-mas-vendido")
    public ResponseEntity<ProductoRankingDTO> traerProductoMasVendido() {
        return ResponseEntity.ok(productoService.productoMasVendido());
    }

}
