package com.prueba.ejerciciosupermercado.service;

import com.prueba.ejerciciosupermercado.Mapper.Mapper;
import com.prueba.ejerciciosupermercado.dto.DetalleVentaDTO;
import com.prueba.ejerciciosupermercado.dto.ProductoRankingDTO;
import com.prueba.ejerciciosupermercado.dto.VentaDTO;
import com.prueba.ejerciciosupermercado.exception.NotFoundException;
import com.prueba.ejerciciosupermercado.exception.StockInsuficienteException;
import com.prueba.ejerciciosupermercado.model.DetalleVenta;
import com.prueba.ejerciciosupermercado.model.Producto;
import com.prueba.ejerciciosupermercado.model.Sucursal;
import com.prueba.ejerciciosupermercado.model.Venta;
import com.prueba.ejerciciosupermercado.repository.ProductoRepository;
import com.prueba.ejerciciosupermercado.repository.SucursalRepository;
import com.prueba.ejerciciosupermercado.repository.VentaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class VentaService implements IVentaService{


    private final ProductoRepository productoRepository;
    private VentaRepository ventaRepository;
    private ProductoRepository productoService;
    private SucursalRepository sucursalRepository;

    public VentaService(VentaRepository ventaRepository, ProductoRepository productoService, SucursalRepository sucursalRepository, ProductoRepository productoRepository) {
        this.ventaRepository = ventaRepository;
        this.productoService = productoService;
        this.sucursalRepository = sucursalRepository;
        this.productoRepository = productoRepository;
    }



    @Override
    public List<VentaDTO> traerVentas() {

        List<Venta> ventas = ventaRepository.findAll();
        List<VentaDTO> ventasDTO = new ArrayList<>();
        VentaDTO dto;



        for(Venta venta : ventas){
            dto = Mapper.toVentaDTO(venta);
            ventasDTO.add(dto);
        }

        return ventasDTO;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO venta) {


        if(venta == null) throw new NotFoundException("VentaDTO es nulo");
        if(venta.getIdSucursal()==null) throw new NotFoundException("Debe indicar que surcursal realiza la venta");
        if(venta.getDetalle() == null || venta.getDetalle().isEmpty()) throw new NotFoundException("Debe incluir al menos un producto en la venta");

        //buscar sucursal

        Sucursal suc = sucursalRepository.findById(venta.getIdSucursal()).
                orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
        if(suc == null){
            throw new NotFoundException("Sucursal no encontrada");
        }


        //crear la venta

        Venta vent = new Venta();
        vent.setFecha(venta.getFecha());
        vent.setEstado(venta.getEstado());
        vent.setSucursal(suc);


        //la lista de detalles
        List<DetalleVenta> detalles = new ArrayList<>();
        double totalCalculado = 0.0;

        for(DetalleVentaDTO detDTO: venta.getDetalle()){
            Producto producto = productoRepository.findById(detDTO.getIdProducto()).
                    orElseThrow(() -> new NotFoundException("Producto con id "+detDTO.getIdProducto()+" no encontrado"));
            if(producto == null){
                throw new NotFoundException("Producto con id "+detDTO.getIdProducto()+" no encontrado");
            }

            if(producto.getCantidad()< detDTO.getCantidadPro()){
                throw new StockInsuficienteException(
                        "Stock insuficiente para el producto '" + producto.getNombre() +
                                "'. Disponible: " + producto.getCantidad() +
                                ", Solicitado: " + detDTO.getCantidadPro()
                );
            }
            producto.setCantidad(producto.getCantidad() - detDTO.getCantidadPro());
            productoRepository.save(producto);


            //crear el detalle de la venta
            DetalleVenta detalleVent = new DetalleVenta();
            detalleVent.setProducto(producto);
            detalleVent.setPrecio(detDTO.getPrecio());
            detalleVent.setCantProd(detDTO.getCantidadPro());
            detalleVent.setVenta(vent);

            detalles.add(detalleVent);
            totalCalculado += detDTO.getPrecio() * detDTO.getCantidadPro();
        }
        //setear de detalle a la venta
        vent.setDetalle(detalles);
        vent.setTotal(totalCalculado);
        //guardar la venta en la base de datos

        Venta guardada = ventaRepository.save(vent);
        return Mapper.toVentaDTO(guardada);

    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO) {

        //Buscar si la venta existe para actualizarla
        Venta v = ventaRepository.findById(id).orElse(null);
        if(v == null) throw new NotFoundException("Venta no encontrada");

        if(ventaDTO.getFecha() != null){
            v.setFecha(ventaDTO.getFecha());
        }
        if(ventaDTO.getEstado() != null){
            v.setEstado(ventaDTO.getEstado());
        }
        //if(ventaDTO.getTotal() != null){
        //  v.setTotal(ventaDTO.getTotal());
        //}
        if(ventaDTO.getIdSucursal() != null){
            Sucursal suc = sucursalRepository.findById(ventaDTO.getIdSucursal()).orElse(null);
            if(suc == null){
                throw new NotFoundException("Sucursal no encontrada");
            }
            v.setSucursal(suc);


        }
        ventaRepository.save(v);

        VentaDTO ventaSalida = Mapper.toVentaDTO(v);
        return ventaSalida;


    }

    @Override
    public void eliminarVenta(Long id) {

        Venta v = ventaRepository.findById(id).
                orElseThrow(() -> new NotFoundException("Venta no encontrada"));
       // para borrado fisico, no lo usaria si fuera borrado logico
        for(DetalleVenta detalle : v.getDetalle()) {
            Producto producto = detalle.getProducto();
            producto.setCantidad(producto.getCantidad() + detalle.getCantProd());
            productoRepository.save(producto);
        }

        ventaRepository.delete(v);

    }

    @Override
    public VentaDTO obtenerVentaPorId(Long id) {
        Venta v = ventaRepository.findById(id).orElseThrow(() -> new NotFoundException("Venta no encontrada"));
        return Mapper.toVentaDTO(v);

    }

    @Override
    public ProductoRankingDTO productoMasVendidoPorStream() {
        List<Venta> ventas = ventaRepository.findAll();

        Map<Producto, Integer> ventasPorProducto = ventas.stream()
                .flatMap(v -> v.getDetalle().stream())
                .collect(Collectors.groupingBy(
                        DetalleVenta::getProducto,
                        Collectors.summingInt(DetalleVenta::getCantProd)
                ));

        Map.Entry<Producto,Integer> maxEntry = ventasPorProducto.entrySet().stream()
                .max(Map.Entry.comparingByValue()).orElseThrow(() -> new NotFoundException("No se encontraron ventas"));

        if(maxEntry==null){
            throw new NotFoundException("No se encontraron ventas");

        }
        ProductoRankingDTO productoRankingDTO = new ProductoRankingDTO();
        productoRankingDTO.setNombreProducto(maxEntry.getKey().getNombre());
        productoRankingDTO.setCantidad(maxEntry.getValue());

        return productoRankingDTO;
    }
}
