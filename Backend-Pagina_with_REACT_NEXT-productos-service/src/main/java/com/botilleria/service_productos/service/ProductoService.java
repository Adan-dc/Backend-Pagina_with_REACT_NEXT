package com.botilleria.service_productos.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.botilleria.service_productos.model.Producto;
import com.botilleria.service_productos.repository.ProductoRepository;

@Service 
public class ProductoService {
    @Autowired 
    private ProductoRepository productoRepository;

    public List<Producto> listarTodos(){
        return productoRepository.findAll();
    }

    public Producto buscarPorIdProducto(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    public Producto guardarProducto(Producto producto){
        return productoRepository.save(producto);
    }

    public Producto actualizarProducto(Long id, Producto productoNuevo) {
        Optional<Producto> producto = productoRepository.findById(id);

        if (producto.isPresent()) {
            Producto productoGuardado = producto.get();
            productoGuardado.setCodigo(productoNuevo.getCodigo());
            productoGuardado.setNombre(productoNuevo.getNombre());
            productoGuardado.setDescripcion(productoNuevo.getDescripcion());
            productoGuardado.setPrecio(productoNuevo.getPrecio());
            productoGuardado.setOferta(productoNuevo.getOferta());
            productoGuardado.setCategoriaid(productoNuevo.getCategoriaid());
            return productoRepository.save(productoGuardado);
        }

        return null;
    }

    public void eliminarProducto(Long id){
        productoRepository.deleteById(id);
    }

    public Producto aplicarOferta(Long id, int oferta) {
    Optional<Producto> producto = productoRepository.findById(id);

        if (producto.isPresent()) {
            Producto productoGuardado = producto.get();
            productoGuardado.setOferta(oferta);
            return productoRepository.save(productoGuardado);
        }

        return null;
    }

    public int calcularPrecioFinal(Producto producto) {
        return producto.getPrecio() - (producto.getPrecio() * producto.getOferta() / 100);
    }

    public Producto guardarImagen(Long id, MultipartFile archivo) throws IOException {
        Optional<Producto> producto = productoRepository.findById(id);

        if (producto.isPresent()) {
            Producto productoGuardado = producto.get();
            productoGuardado.setImagenDatos(archivo.getBytes());
            productoGuardado.setImagenTipo(archivo.getContentType());
            productoGuardado.setImagen("/api/v1/productos/" + id + "/imagen");
            return productoRepository.save(productoGuardado);
        }

        return null;
    }
    
}
