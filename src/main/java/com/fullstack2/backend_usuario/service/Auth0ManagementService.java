package com.fullstack2.backend_usuario.service;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
public class Auth0ManagementService {

    @Value("${auth0.management.domain}")
    private String domain;

    @Value("${auth0.management.client-id}")
    private String clientId;

    @Value("${auth0.management.client-secret}")
    private String clientSecret;

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper;

    public Auth0ManagementService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public void actualizarUsuario(String auth0Id, String nombre, String email) {
        try {
            String token = obtenerToken();

            Map<String, String> datosUsuario = Map.of(
                "name", nombre,
                "email", email
            );

            String cuerpo = objectMapper.writeValueAsString(datosUsuario);
            String idCodificado = URLEncoder.encode(
                auth0Id,
                StandardCharsets.UTF_8
            );

            HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(
                    "https://" + domain + "/api/v2/users/" + idCodificado
                ))
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .method("PATCH", HttpRequest.BodyPublishers.ofString(cuerpo))
                .build();

            HttpResponse<String> respuesta = httpClient.send(
                solicitud,
                HttpResponse.BodyHandlers.ofString()
            );

            if (respuesta.statusCode() < 200 || respuesta.statusCode() >= 300) {
                throw new IllegalStateException(
                    "Auth0 rechazó la actualización. Código: "
                        + respuesta.statusCode()
                );
            }

        } catch (Exception error) {
            throw new IllegalStateException(
                "No se pudo actualizar el usuario en Auth0.",
                error
            );
        }
    }

    private String obtenerToken() throws Exception {
        Map<String, String> datosToken = Map.of(
            "grant_type", "client_credentials",
            "client_id", clientId,
            "client_secret", clientSecret,
            "audience", "https://" + domain + "/api/v2/",
            "scope", "update:users"
        );

        String cuerpo = objectMapper.writeValueAsString(datosToken);

        HttpRequest solicitud = HttpRequest.newBuilder()
            .uri(URI.create("https://" + domain + "/oauth/token"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(cuerpo))
            .build();

        HttpResponse<String> respuesta = httpClient.send(
            solicitud,
            HttpResponse.BodyHandlers.ofString()
        );

        if (respuesta.statusCode() < 200 || respuesta.statusCode() >= 300) {
            throw new IllegalStateException(
                "Auth0 no entregó el token. Código: " + respuesta.statusCode()
            );
        }

        JsonNode respuestaJson = objectMapper.readTree(respuesta.body());
        return respuestaJson.get("access_token").asText();
    }
}