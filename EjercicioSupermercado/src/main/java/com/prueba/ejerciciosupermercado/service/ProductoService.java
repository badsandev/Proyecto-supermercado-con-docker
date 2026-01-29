package com.prueba.ejerciciosupermercado.service;

import com.prueba.ejerciciosupermercado.Mapper.Mapper;
import com.prueba.ejerciciosupermercado.dto.ProductoDTO;
import com.prueba.ejerciciosupermercado.dto.ProductoRankingDTO;
import com.prueba.ejerciciosupermercado.exception.NotFoundException;
import com.prueba.ejerciciosupermercado.model.Producto;
import com.prueba.ejerciciosupermercado.repository.ProductoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService{

    private ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;

    }



    @Override
    public List<ProductoDTO> traerProductos() {
        return productoRepository.findAll().stream().map(Mapper::toProductoDTO).toList();
    }

    @Override

    public ProductoDTO crearProdcutos(ProductoDTO producto) {

        Producto prod = Producto.builder()
                .nombre(producto.getNombre())
                .categoria(producto.getCategoria())
                .precio(producto.getPrecio())
                .cantidad(producto.getCantidad())
                .build();

        Producto guardado = productoRepository.save(prod);
        return Mapper.toProductoDTO(guardado);
    }


    @Override
    public ProductoDTO actualizarSucursal(Long id, ProductoDTO productoDTO) {

        Producto prod = productoRepository.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        prod.setNombre(productoDTO.getNombre());
        prod.setCategoria(productoDTO.getCategoria());
        prod.setPrecio(productoDTO.getPrecio());
        prod.setCantidad(productoDTO.getCantidad());

        return Mapper.toProductoDTO(productoRepository.save(prod));


    }

    @Override
    public void eliminarProducto(Long id) {


        if(!productoRepository.existsById(id)){
            throw new NotFoundException("Producto no encontrado para eliminar");
        }
        productoRepository.deleteById(id);


    }

    @Override
    public ProductoDTO traerProductoPorId(Long id) {

        Producto producto = productoRepository.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        return Mapper.toProductoDTO(producto);

    }

    @Override
    public ProductoRankingDTO productoMasVendido() {
        var pagina = productoRepository.obtenerRankingProductos(PageRequest.of(0, 1));

        if (pagina.isEmpty()) {
            throw new NotFoundException("No hay productos vendidos");
        }

        return pagina.getContent().get(0);
    }




}
