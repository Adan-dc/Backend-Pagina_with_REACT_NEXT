package com.fullstack2.backend_usuario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;


@SpringBootApplication
@EnableMethodSecurity
public class BackendUsuarioApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendUsuarioApplication.class, args);
	}

}
