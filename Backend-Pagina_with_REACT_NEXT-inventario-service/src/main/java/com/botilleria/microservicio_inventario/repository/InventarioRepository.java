package com.botilleria.microservicio_inventario.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.botilleria.microservicio_inventario.model.Inventario;

@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Long> {

    Optional<Inventario> findByProductoId(Long productoId);

    @Query(value = "SELECT * FROM inventario WHERE producto_id = ?1 FOR UPDATE", nativeQuery = true)
    Optional<Inventario> buscarProductoParaActualizar(Long productoId);

    @Query(value = "SELECT * FROM inventario WHERE id = ?1 FOR UPDATE", nativeQuery = true)
    Optional<Inventario> buscarInventarioParaActualizar(Long id);

}