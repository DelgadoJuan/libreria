package com.juan.libreria.infrastructure.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO para enviar datos de un libro en las respuestas de la API.
 * 
 * @author Juan
 * @version 1.0
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Schema(description = "Datos de un libro en la respuesta")
public class BookResponseDto {
    
    @Schema(description = "ID único del libro (UUID)", example = "123e4567-e89b-12d3-a456-426614174000")
    private UUID id;
    
    @Schema(description = "Título del libro", example = "El Quijote de la Mancha")
    private String title;
    
    @Schema(description = "Nombre del autor del libro", example = "Miguel de Cervantes")
    private String author;
    
    @Schema(description = "ISBN del libro (13 dígitos)", example = "9780123456789")
    private String isbn;
    
    @Schema(description = "Fecha de publicación del libro", example = "1605-01-16")
    private LocalDate publicationDate;
    
    @Schema(description = "Precio del libro", example = "25.99")
    private BigDecimal price;
    
    @Schema(description = "Indica si el libro está disponible", example = "true")
    private boolean available;
}
