package com.botilleria.service_ordenes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.botilleria.service_ordenes.model.Orden;
import com.botilleria.service_ordenes.service.OrdenService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/ordenes")
@Tag(name = "Orden", description = "Órdenes de compra")
@CrossOrigin(origins = "*")
public class OrdenController {

    @Autowired
    private OrdenService ordenService;

    @Operation(summary = "Listar todas las órdenes")
    @GetMapping
    public List<Orden> listar() {
        return ordenService.listarTodas();
    }

    @Operation(summary = "Detalle de una orden")
    @GetMapping("/{id}")
    public ResponseEntity<Orden> obtener(@PathVariable Long id) {
        Orden orden = ordenService.buscarPorIdOrden(id);
        if (orden == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(orden);
    }

    @Operation(summary = "Historial de órdenes de un cliente")
    @GetMapping("/cliente/{clienteId}")
    public List<Orden> historialCliente(@PathVariable Long clienteId) {
        return ordenService.listarPorCliente(clienteId);
    }

    @Operation(summary = "Registrar una orden de compra")
    @PostMapping
    public ResponseEntity<Orden> crear(@RequestBody Orden orden) {
        return ResponseEntity.ok(ordenService.guardarOrden(orden));
    }

    @Operation(summary = "Actualizar la dirección de entrega de una orden")
    @PutMapping("/{id}")
    public ResponseEntity<Orden> actualizar(@PathVariable Long id, @RequestBody Orden orden) {
        Orden actualizada = ordenService.actualizarOrden(id, orden);
        if (actualizada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizada);
    }

    @Operation(summary = "Eliminar una orden")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ordenService.eliminarOrden(id);
        return ResponseEntity.noContent().build();
    }
}