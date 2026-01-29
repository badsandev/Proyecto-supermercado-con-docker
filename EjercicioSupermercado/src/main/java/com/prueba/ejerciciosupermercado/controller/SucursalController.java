package com.prueba.ejerciciosupermercado.controller;

import com.prueba.ejerciciosupermercado.dto.SucursalDTO;
import com.prueba.ejerciciosupermercado.service.ISurcursalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

    private ISurcursalService sucursalService;
    public SucursalController(ISurcursalService sucursalService){
        this.sucursalService = sucursalService;
    }

    @GetMapping
    public ResponseEntity<List<SucursalDTO>> traerSucursales() {

        return ResponseEntity.ok(sucursalService.traerSucursales());

    }
    @PostMapping
    public ResponseEntity<SucursalDTO> crearSucursal(@RequestBody SucursalDTO sucursalDTO) {
        SucursalDTO creado = sucursalService.crearSucursal(sucursalDTO);

        return ResponseEntity.created(URI.create("/api/sucursales"+creado.getId())).body(creado);



    }
    @PutMapping("/{id}")
    public ResponseEntity<SucursalDTO> actualizarSucursal(@PathVariable Long id, @RequestBody SucursalDTO sucursalDTO) {

        return ResponseEntity.ok(sucursalService.actualizarSucursal(id, sucursalDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSucursal(@PathVariable Long id) {
        sucursalService.eliminarSucursal(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SucursalDTO> obtenerSucursalPorId(@PathVariable Long id) {
        SucursalDTO sucursalDTO = sucursalService.traerSucursalPorId(id);
        return ResponseEntity.ok(sucursalDTO);
    }





}
