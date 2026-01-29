package com.prueba.ejerciciosupermercado.service;

import com.prueba.ejerciciosupermercado.Mapper.Mapper;
import com.prueba.ejerciciosupermercado.dto.SucursalDTO;
import com.prueba.ejerciciosupermercado.exception.NotFoundException;
import com.prueba.ejerciciosupermercado.model.Producto;
import com.prueba.ejerciciosupermercado.model.Sucursal;
import com.prueba.ejerciciosupermercado.repository.SucursalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalService implements ISurcursalService{


    private SucursalRepository sucursalRepository;

    public SucursalService(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    @Override
    public List<SucursalDTO> traerSucursales() {

     return sucursalRepository.findAll().stream().map(Mapper::toSucursalDTO).toList();



    }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursal) {
        Sucursal suc = Sucursal.builder()
                .id(sucursal.getId())
                .nombre(sucursal.getNombre())
                .direccion(sucursal.getDireccion())
                .build();

        return Mapper.toSucursalDTO(sucursalRepository.save(suc));

    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursal) {

        Sucursal suc = sucursalRepository.findById(id).orElseThrow(() -> new RuntimeException("Sucursal no encontrada"));

        suc.setId(id);
        suc.setNombre(sucursal.getNombre());

        return Mapper.toSucursalDTO(sucursalRepository.save(suc));


    }

    @Override
    public void eliminarSucursal(Long id) {

        if(!sucursalRepository.existsById(id)){
            throw new RuntimeException("Sucursal no encontrada");

        }
        sucursalRepository.deleteById(id);



    }

    @Override
    public SucursalDTO traerSucursalPorId(Long id) {
        Sucursal sucursal = sucursalRepository.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        return Mapper.toSucursalDTO(sucursal);
    }
}
