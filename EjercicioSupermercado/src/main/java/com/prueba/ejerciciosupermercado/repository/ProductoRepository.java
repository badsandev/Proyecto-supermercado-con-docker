package com.prueba.ejerciciosupermercado.repository;

import com.prueba.ejerciciosupermercado.dto.ProductoRankingDTO;
import com.prueba.ejerciciosupermercado.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import com.prueba.ejerciciosupermercado.dto.ProductoRankingDTO;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Optional<Producto> findByNombreIgnoreCase(String nombre);


    //Page<Producto> findById(Pageable paginacion);
    @Query("""
   SELECT new com.prueba.ejerciciosupermercado.dto.ProductoRankingDTO(
       p.id,
       p.nombre,
       p.cantidad,
       SUM(dv.cantProd)
   )
   FROM DetalleVenta dv
   JOIN dv.producto p
   GROUP BY p.id, p.nombre, p.cantidad
   ORDER BY SUM(dv.cantProd) DESC
   LIMIT 1
   """)
    Page<ProductoRankingDTO> obtenerRankingProductos(Pageable pageable);



}
