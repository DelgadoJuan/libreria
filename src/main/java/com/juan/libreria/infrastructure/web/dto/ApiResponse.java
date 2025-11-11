package com.juan.libreria.infrastructure.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO genérico para estandarizar las respuestas de la API.
 * Envuelve los datos con campos de éxito, mensaje y error.
 * 
 * @param <T> Tipo de datos que contiene la respuesta
 * @author Juan
 * @version 1.0
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Schema(description = "Respuesta estándar de la API")
public class ApiResponse<T> {
    
    @Schema(description = "Indica si la operación fue exitosa", example = "true")
    private boolean success;
    
    @Schema(description = "Mensaje descriptivo de la operación", example = "Libro creado exitosamente")
    private String message;
    
    @Schema(description = "Datos de la respuesta")
    private T data;
    
    @Schema(description = "Código de error si la operación falló", example = "BOOK_NOT_FOUND")
    private String error;

    /**
     * Crea una respuesta exitosa con datos y mensaje.
     * 
     * @param <T> Tipo de datos
     * @param data Datos de la respuesta
     * @param message Mensaje descriptivo
     * @return Respuesta exitosa
     */
    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(true, message, data, null);
    }

    /**
     * Crea una respuesta exitosa solo con datos.
     * 
     * @param <T> Tipo de datos
     * @param data Datos de la respuesta
     * @return Respuesta exitosa
     */
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, null, data, null);
    }

    /**
     * Crea una respuesta exitosa solo con mensaje (sin datos).
     * 
     * @param <T> Tipo de datos
     * @param message Mensaje descriptivo
     * @return Respuesta exitosa
     */
    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(true, message, null, null);
    }

    /**
     * Crea una respuesta de error con código y mensaje.
     * 
     * @param <T> Tipo de datos
     * @param error Código de error
     * @param message Mensaje descriptivo del error
     * @return Respuesta de error
     */
    public static <T> ApiResponse<T> error(String error, String message) {
        return new ApiResponse<>(false, message, null, error);
    }

    /**
     * Crea una respuesta de error solo con código.
     * 
     * @param <T> Tipo de datos
     * @param error Código de error
     * @return Respuesta de error
     */
    public static <T> ApiResponse<T> error(String error) {
        return new ApiResponse<>(false, null, null, error);
    }
}

