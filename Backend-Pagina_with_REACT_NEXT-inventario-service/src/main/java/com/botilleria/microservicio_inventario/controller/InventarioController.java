package com.botilleria.microservicio_inventario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.botilleria.microservicio_inventario.model.Inventario;
import com.botilleria.microservicio_inventario.service.InventarioService;

    @RestController
    @RequestMapping("/api/inventario")
    @CrossOrigin(origins = "http://localhost:3000")
    public class InventarioController {

        @Autowired
        private InventarioService inventarioService;

        @GetMapping
        public ResponseEntity<List<Inventario>> listarInventario() {
            return ResponseEntity.ok(
                inventarioService.listarInventario());
        }

        @GetMapping("/{id}")
        public ResponseEntity<Inventario> buscarPorId(
                @PathVariable Long id) {
            return ResponseEntity.ok(
                inventarioService.buscarPorId(id));
        }

        @GetMapping("/producto/{productoId}")
        public ResponseEntity<Inventario> buscarPorProductoId(
                @PathVariable Long productoId) {
            return ResponseEntity.ok(
                inventarioService.buscarPorProductoId(productoId));
        }

        @PostMapping
        public ResponseEntity<Inventario> crearInventario(
                @RequestBody Inventario inventario) {
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(inventarioService.crearInventario(inventario));
        }

        @PatchMapping("/{id}")
        public ResponseEntity<Inventario> actualizarInventario(
                @PathVariable Long id,
                @RequestBody Inventario inventario) {
            return ResponseEntity.ok(
                inventarioService.actualizarInventario(id, inventario));
        }

        @GetMapping("/critico")
        public ResponseEntity<List<Inventario>> listarStockCritico() {
            return ResponseEntity.ok(
                inventarioService.listarStockCritico());
        }

        public record SolicitudDescuento(
        Long ordenId,
        Integer cantidad
    ) {}

    @PostMapping("/producto/{productoId}/descontar")
    public ResponseEntity<Inventario> descontarStock(
            @PathVariable Long productoId,
            @RequestBody SolicitudDescuento solicitud) {

        return ResponseEntity.ok(
            inventarioService.descontarStock(
                solicitud.ordenId(),
                productoId,
                solicitud.cantidad()
            )
        );
    }

    public record SolicitudOrden(
    Long ordenId,
    List<InventarioService.DetalleStock> productos
        ) {}

    @PostMapping("/orden/descontar")
    public ResponseEntity<List<Inventario>> descontarOrden(
            @RequestBody SolicitudOrden solicitud) {

        return ResponseEntity.ok(
            inventarioService.descontarOrden(
                solicitud.ordenId(),
                solicitud.productos()
            )
        );
    }

}