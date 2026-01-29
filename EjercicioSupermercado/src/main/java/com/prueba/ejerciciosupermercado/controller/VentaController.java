package com.prueba.ejerciciosupermercado.controller;

import com.prueba.ejerciciosupermercado.dto.VentaDTO;
import com.prueba.ejerciciosupermercado.service.IVentaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {


    public IVentaService ventaService;

    public VentaController(IVentaService ventaService) {
        this.ventaService = ventaService;
    }


    @GetMapping
    public ResponseEntity<List<VentaDTO>> traerVentas() {
        List<VentaDTO> ventas = ventaService.traerVentas();
        return ResponseEntity.ok(ventas);
    }
    @PostMapping
    public ResponseEntity<VentaDTO> crearVenta(@RequestBody VentaDTO venta) {
        VentaDTO creado = ventaService.crearVenta(venta);

        return ResponseEntity.created(URI.create("/api/ventas/" + creado.getId())).body(creado);
    }
    @PutMapping("/{id}")
    public ResponseEntity<VentaDTO> actualizarVenta(@PathVariable Long id, @RequestBody VentaDTO venta) {
        return ResponseEntity.ok(ventaService.actualizarVenta(id, venta));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVenta(@PathVariable Long id) {
        ventaService.eliminarVenta(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaDTO> obtenerVentaPorId(@PathVariable Long id) {
        VentaDTO venta = ventaService.obtenerVentaPorId(id);
        return ResponseEntity.ok(venta);
    }



}
