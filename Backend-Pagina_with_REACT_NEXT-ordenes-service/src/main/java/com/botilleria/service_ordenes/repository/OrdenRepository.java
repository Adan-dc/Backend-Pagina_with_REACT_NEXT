package com.botilleria.service_ordenes.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.botilleria.service_ordenes.model.Orden;

public interface OrdenRepository extends JpaRepository<Orden, Long> {

    List<Orden> findByClienteId(Long clienteId);
}