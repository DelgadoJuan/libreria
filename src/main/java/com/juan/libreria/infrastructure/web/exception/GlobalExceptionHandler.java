package com.juan.libreria.infrastructure.web.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import com.juan.libreria.domain.exception.BookNotFoundException;
import com.juan.libreria.domain.exception.BookAlreadyExist;
import com.juan.libreria.domain.exception.BookInvalid;
import com.juan.libreria.infrastructure.web.dto.ApiResponse;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;
import org.springframework.web.bind.MethodArgumentNotValidException;

/**
 * Manejador global de excepciones para la aplicación.
 * Captura las excepciones lanzadas en los controladores y las convierte en respuestas HTTP estandarizadas.
 * 
 * @author Juan
 * @version 1.0
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    /**
     * Maneja las excepciones cuando un libro no se encuentra.
     * 
     * @param ex Excepción de libro no encontrado
     * @return Respuesta HTTP 404 con el error
     */
    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleBookNotFoundException(BookNotFoundException ex) {
        ApiResponse<Object> response = ApiResponse.error(
            "BOOK_NOT_FOUND",
            ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    /**
     * Maneja las excepciones cuando se intenta crear o actualizar un libro con un ISBN que ya existe.
     * 
     * @param ex Excepción de libro ya existente
     * @return Respuesta HTTP 400 con el error
     */
    @ExceptionHandler(BookAlreadyExist.class)
    public ResponseEntity<ApiResponse<Object>> handleBookAlreadyExist(BookAlreadyExist ex) {
        ApiResponse<Object> response = ApiResponse.error(
            "BOOK_ALREADY_EXISTS",
            ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    /**
     * Maneja las excepciones cuando los datos de un libro son inválidos.
     * 
     * @param ex Excepción de libro inválido
     * @return Respuesta HTTP 400 con el error
     */
    @ExceptionHandler(BookInvalid.class)
    public ResponseEntity<ApiResponse<Object>> handleBookInvalid(BookInvalid ex) {
        ApiResponse<Object> response = ApiResponse.error(
            "BOOK_INVALID",
            ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    /**
     * Maneja las excepciones de validación de campos (anotaciones @Valid).
     * Captura los errores de validación y los formatea en un mensaje legible.
     * 
     * @param ex Excepción de validación
     * @return Respuesta HTTP 400 con los errores de validación
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationExceptions(
        MethodArgumentNotValidException ex) {
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> 
            errors.put(error.getField(), error.getDefaultMessage())
        );
        
        ApiResponse<Object> response = ApiResponse.error(
            "VALIDATION_ERROR",
            "Error de validación: " + errors.entrySet().stream().map(entry -> entry.getKey() + ": " + entry.getValue()).collect(Collectors.joining(", "))
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
