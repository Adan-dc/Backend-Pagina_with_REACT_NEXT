package com.fullstack2.backend_usuario.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fullstack2.backend_usuario.model.Usuario;
import com.fullstack2.backend_usuario.service.UsuarioService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;

@RestController   
@RequestMapping ("/api/v1/usuarios")
public class UsuarioController {
    @Autowired 
    private UsuarioService usuarioService;

    @GetMapping 
    @PreAuthorize("@usuarioService.esAdministrador(authentication.name)")
    public List<Usuario> listar(){
        return usuarioService.listarTodos();
    }

    @GetMapping("/rol/{rol}")
    @PreAuthorize("@usuarioService.esAdministrador(authentication.name)")
    public List<Usuario> filtrarUsuario(@PathVariable String rol) {
        return usuarioService.buscarPorRol(rol);
    }

    @PostMapping("/me/sincronizar")
    @PreAuthorize("isAuthenticated()")
    public Usuario sincronizarMiCuenta(
            Authentication authentication,
            @RequestBody DatosPerfilRequest datos
    ) {
        String auth0Id = authentication.getName();

        return usuarioService.sincronizarCuentaAuth0(
            auth0Id,
            datos.nombre(),
            datos.email()
        );
    }

    public record DatosPerfilRequest(
            String nombre,
            String email
    ) {}

    @PostMapping("/crear")
    @PreAuthorize("@usuarioService.esAdministrador(authentication.name)")
    public Usuario crear(@Valid @RequestBody Usuario usuario){
        return usuarioService.crearUsuario(usuario);
    } 

    @PutMapping("/{id}")
    @PreAuthorize("@usuarioService.esAdministrador(authentication.name)")
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @Valid @RequestBody Usuario usuarioNuevo) {
        return ResponseEntity.ok(usuarioService.actualizarUsuario(id, usuarioNuevo));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@usuarioService.esAdministrador(authentication.name)")
    public ResponseEntity<Void> eliminarTrabajador(@PathVariable Long id){
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}")
    @PreAuthorize("@usuarioService.esAdminOVendedor(authentication.name)")
    public Usuario buscarPorId(@PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    }
}
