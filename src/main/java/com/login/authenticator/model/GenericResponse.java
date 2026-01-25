package com.login.authenticator.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO genérico para respuestas simplificadas de la API.
 * Se utiliza principalmente para confirmar operaciones exitosas que no requieren
 * devolver una entidad, o para estructurar mensajes de error controlados.
 * * @author SebasCodeDev
 * @since 2026-02-25
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GenericResponse {

    /**
     * Código de estado HTTP (ej. 200, 400, 404).
     * Facilita al cliente la lógica de manejo de respuestas sin inspeccionar headers.
     */
    private int status;

    /**
     * Mensaje descriptivo sobre el resultado de la operación.
     * En caso de error, contiene una explicación legible para el usuario o desarrollador.
     */
    private String message;
}