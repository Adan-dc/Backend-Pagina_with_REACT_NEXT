package com.botilleria.service_productos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.botilleria.service_productos.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
