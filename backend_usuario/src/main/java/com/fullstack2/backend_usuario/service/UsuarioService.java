package com.fullstack2.backend_usuario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fullstack2.backend_usuario.model.Usuario;
import com.fullstack2.backend_usuario.repository.UsuarioRespository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import jakarta.transaction.Transactional;

@Service
public class UsuarioService {
    @Autowired 
    private UsuarioRespository usuarioRepository;
    @Autowired
    private Auth0ManagementService auth0ManagementService;

    public boolean esAdministrador(String auth0Id) {
        var usuarioEncontrado = usuarioRepository.findByAuth0Id(auth0Id);
    
        if (usuarioEncontrado.isEmpty()) {
            return false;
        }
    
        return "ADMIN".equals(usuarioEncontrado.get().getRol());
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public List<Usuario> buscarPorRol(String rol) {
        return usuarioRepository.findByRol(rol);
    }

    @Transactional 
    public Usuario crearUsuario(Usuario admin){
        return usuarioRepository.save(admin);
    }

    @Transactional
    public Usuario actualizarUsuario(Long id, Usuario usuarioNuevo) {
        Usuario usuarioGuardado = usuarioRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"
                ));

        String nombreNuevo = usuarioNuevo.getNombre().trim();
        String emailNuevo = usuarioNuevo.getEmail().trim();

        boolean cambioNombre =
                !nombreNuevo.equals(usuarioGuardado.getNombre());

        boolean cambioEmail =
                !emailNuevo.equalsIgnoreCase(usuarioGuardado.getEmail());

        if (
            cambioEmail &&
            usuarioRepository.existsByEmailAndIdNot(emailNuevo, id)
        ) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe otro usuario con ese correo"
            );
        }
        
        if (
            (cambioNombre || cambioEmail) &&
            usuarioGuardado.getAuth0Id() != null &&
            !usuarioGuardado.getAuth0Id().isBlank()
        ) {
            auth0ManagementService.actualizarUsuario(
                    usuarioGuardado.getAuth0Id(),
                    nombreNuevo,
                    emailNuevo
            );
        }

        usuarioGuardado.setNombre(nombreNuevo);
        usuarioGuardado.setEmail(emailNuevo);
        usuarioGuardado.setRol(usuarioNuevo.getRol());

        return usuarioRepository.save(usuarioGuardado);
    }

    public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }

    @Transactional
    public Usuario sincronizarCuentaAuth0(String auth0Id, String nombre, String email) {
        Optional<Usuario> existente = usuarioRepository.findByAuth0Id(auth0Id);

        if (existente.isPresent()) {
            return existente.get();
        }

        if (email == null || email.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Auth0 no entregó un correo para esta cuenta"
            );
        }

        if (usuarioRepository.existsByEmailIgnoreCase(email.trim())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe un usuario con ese correo en la base de datos"
            );
        }

        Usuario nuevo = new Usuario();
        nuevo.setAuth0Id(auth0Id);
        nuevo.setNombre(nombre);
        nuevo.setEmail(email.trim());
        nuevo.setRol("CLIENTE");

        return usuarioRepository.save(nuevo);
    }
        public boolean esAdminOVendedor(String auth0Id) {
        var usuarioEncontrado = usuarioRepository.findByAuth0Id(auth0Id);

        if (usuarioEncontrado.isEmpty()) {
            return false;
        }

        String rol = usuarioEncontrado.get().getRol();
        return "ADMIN".equals(rol) || "VENDEDOR".equals(rol);
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"
                ));
    }
}
