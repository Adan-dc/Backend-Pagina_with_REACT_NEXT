package com.botilleria.microservicio_inventario.service;

import java.util.List;
import java.util.ArrayList;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;

import com.botilleria.microservicio_inventario.model.Inventario;
import com.botilleria.microservicio_inventario.repository.InventarioRepository;
import com.botilleria.microservicio_inventario.model.DescuentoStock;
import com.botilleria.microservicio_inventario.repository.DescuentoStockRepository;

@Service
public class InventarioService {

    @Autowired
    private InventarioRepository inventarioRepository;

    @Autowired
    private DescuentoStockRepository descuentoStockRepository;

    public List<Inventario> listarInventario() {
        return inventarioRepository.findAll();
    }

    public Inventario buscarPorId(Long id) {
        return inventarioRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Inventario no encontrado"));
    }

    public Inventario buscarPorProductoId(Long productoId) {
        return inventarioRepository.findByProductoId(productoId)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Producto sin inventario"));
    }

    public Inventario crearInventario(Inventario inventario) {
        if (inventario.getProductoId() == null
                || inventario.getStockDisponible() == null
                || inventario.getStockCritico() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Faltan datos del inventario");
        }
        if (inventarioRepository.findByProductoId(
                inventario.getProductoId()).isPresent()) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "El producto ya tiene inventario");
        }
        if (inventario.getStockDisponible() < 0
                || inventario.getStockCritico() < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El stock no puede ser negativo");
        }
        inventario.setId(null);
        return inventarioRepository.save(inventario);
    }

    @Transactional
    public Inventario actualizarInventario(
        Long id, Inventario datos) {
        Inventario inventario = inventarioRepository
        .buscarInventarioParaActualizar(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Inventario no encontrado"));
        if (datos.getStockDisponible() != null) {
            if (datos.getStockDisponible() < 0) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Stock no válido");
            }
            inventario.setStockDisponible(
                datos.getStockDisponible());
        }

        if (datos.getStockCritico() != null) {
            if (datos.getStockCritico() < 0) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Stock crítico no válido");
            }
            inventario.setStockCritico(
                datos.getStockCritico());
        }
        return inventarioRepository.save(inventario);
    }

    public List<Inventario> listarStockCritico() {
        return inventarioRepository.findAll()
            .stream()
            .filter(inventario ->
                inventario.getStockDisponible()
                <= inventario.getStockCritico())
            .toList();
    }

    @Transactional
    public Inventario descontarStock(
            Long ordenId, Long productoId, Integer cantidad) {

        if (ordenId == null || ordenId <= 0
                || productoId == null || productoId <= 0
                || cantidad == null || cantidad <= 0) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Datos no válidos");
        }

        Inventario inventario = inventarioRepository
            .buscarProductoParaActualizar(productoId)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Inventario no encontrado"));

        var descuentoAnterior = descuentoStockRepository
            .findByOrdenIdAndProductoId(ordenId, productoId);

        if (descuentoAnterior.isPresent()) {

            if (!descuentoAnterior.get().getCantidad().equals(cantidad)) {
                throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "La orden ya tiene otro descuento");
            }

            return inventario;
        }

        if (inventario.getStockDisponible() < cantidad) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Stock insuficiente");
        }

        inventario.setStockDisponible(
            inventario.getStockDisponible() - cantidad
        );

        inventarioRepository.save(inventario);

        DescuentoStock descuento = new DescuentoStock();

        descuento.setOrdenId(ordenId);
        descuento.setProductoId(productoId);
        descuento.setCantidad(cantidad);

        descuentoStockRepository.save(descuento);

        return inventario;
    }

    public record DetalleStock(
    Long productoId,
    Integer cantidad
    ) {}

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public List<Inventario> descontarOrden(
            Long ordenId, List<DetalleStock> productos) {

        if (ordenId == null || ordenId <= 0
                || productos == null || productos.isEmpty()) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Orden no válida");
        }

        TreeMap<Long, Integer> cantidades = new TreeMap<>();

        for (DetalleStock producto : productos) {

            if (producto == null
                    || producto.productoId() == null
                    || producto.productoId() <= 0
                    || producto.cantidad() == null
                    || producto.cantidad() <= 0) {

                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Producto o cantidad no válida");
            }

            if (cantidades.containsKey(producto.productoId())) {

                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Producto repetido en la orden");
            }

            cantidades.put(
                producto.productoId(),
                producto.cantidad()
            );
        }

        List<Inventario> resultados = new ArrayList<>();

        for (Long productoId : cantidades.keySet()) {

            Inventario inventario = descontarStock(
                ordenId,
                productoId,
                cantidades.get(productoId)
            );

            resultados.add(inventario);
        }

        return resultados;
    }

}