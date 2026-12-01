package com.botilleria.service_ordenes.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.botilleria.service_ordenes.model.DetalleOrden;
import com.botilleria.service_ordenes.model.Orden;
import com.botilleria.service_ordenes.repository.OrdenRepository;

@Service
public class OrdenService {

    @Autowired
    private OrdenRepository ordenRepository;

    public List<Orden> listarTodas() {
        return ordenRepository.findAll();
    }

    public Orden buscarPorIdOrden(Long id) {
        return ordenRepository.findById(id).orElse(null);
    }

    public List<Orden> listarPorCliente(Long clienteId) {
        return ordenRepository.findByClienteId(clienteId);
    }

    @Transactional
    public Orden guardarOrden(Orden orden) {
        orden.setFecha(LocalDate.now());
        int total = 0;
        for (DetalleOrden detalle : orden.getProductos()) {
            detalle.setOrden(orden);
            total += detalle.getPrecio() * detalle.getCantidad();
        }
        orden.setTotal(total);
        Orden guardada = ordenRepository.save(orden);
        guardada.setCodigo(String.format("ORD-%03d", guardada.getId()));
        return ordenRepository.save(guardada);
    }

    public Orden actualizarOrden(Long id, Orden ordenNueva) {
        Optional<Orden> orden = ordenRepository.findById(id);

        if (orden.isPresent()) {
            Orden ordenGuardada = orden.get();
            ordenGuardada.setCalle(ordenNueva.getCalle());
            ordenGuardada.setDepartamento(ordenNueva.getDepartamento());
            ordenGuardada.setRegion(ordenNueva.getRegion());
            ordenGuardada.setComuna(ordenNueva.getComuna());
            ordenGuardada.setIndicaciones(ordenNueva.getIndicaciones());
            return ordenRepository.save(ordenGuardada);
        }

        return null;
    }

    public void eliminarOrden(Long id) {
        ordenRepository.deleteById(id);
    }
}