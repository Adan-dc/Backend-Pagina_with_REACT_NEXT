package com.botilleria.microservicio_inventario.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.botilleria.microservicio_inventario.model.DescuentoStock;

@Repository
public interface DescuentoStockRepository
        extends JpaRepository<DescuentoStock, Long> {

    Optional<DescuentoStock> findByOrdenIdAndProductoId(
        Long ordenId, Long productoId
    );
}