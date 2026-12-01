package com.fullstack2.backend_usuario.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fullstack2.backend_usuario.model.Usuario;

public interface UsuarioRespository extends JpaRepository <Usuario, Long>{
    List<Usuario> findByRol(String rol);
    Optional<Usuario> findByAuth0Id(String auth0Id);
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByEmailIgnoreCase(String email);
}
