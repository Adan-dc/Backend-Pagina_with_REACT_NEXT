package com.fullstack2.backend_usuario.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "auth0_id", unique = true)
    private String auth0Id;
    @NotBlank(message = "El rol es obligatorio")
    @Pattern(
        regexp = "^(ADMIN|CLIENTE|VENDEDOR)$",
        message = "El rol debe ser ADMIN, CLIENTE o VENDEDOR"
    )
    private String rol;
    private String nombre;
    @Column(unique = true)
    private String email;
}
