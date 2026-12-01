package com.botilleria.microservicio_categoria.service;

import java.util.List;

import com.botilleria.microservicio_categoria.model.Categoria;
import com.botilleria.microservicio_categoria.repository.CategoriaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> listarTodas() {
        return categoriaRepository.findAll();
    }

    public Categoria obtenerCategoria(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontró la categoría"));
    }

    @Transactional
    public Categoria crearCategoria(Categoria datos) {
        Categoria categoria = new Categoria();
        categoria.setNombre(validarTexto(datos.getNombre(), "nombre"));
        categoria.setDescripcion(validarTexto(datos.getDescripcion(), "descripción"));

        return categoriaRepository.save(categoria);
    }

    @Transactional
    public Categoria editarCategoria(Long id, Categoria datos) {
        Categoria categoria = obtenerCategoria(id);
        if (datos.getNombre() == null && datos.getDescripcion() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Envía el nombre o la descripción");
        }
        if (datos.getNombre() != null) {
            categoria.setNombre(validarTexto(datos.getNombre(), "nombre"));
        }
        if (datos.getDescripcion() != null) {
            categoria.setDescripcion(validarTexto(datos.getDescripcion(), "descripción"));
        }
        return categoriaRepository.save(categoria);
    }

    private String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo " + campo + " es obligatorio");
        }
        return valor.strip();
    }
}