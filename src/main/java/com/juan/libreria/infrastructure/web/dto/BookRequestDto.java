package com.juan.libreria.infrastructure.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO para recibir datos de un libro en las peticiones de creación y actualización.
 * 
 * @author Juan
 * @version 1.0
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Schema(description = "Datos de un libro para crear o actualizar")
public class BookRequestDto {
    
    @NotBlank(message = "El título es requerido")
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    @Schema(description = "Título del libro", example = "El Quijote de la Mancha", required = true, minLength = 3, maxLength = 100)
    private String title;
    
    @NotBlank(message = "El autor es requerido")
    @Size(min = 3, max = 50, message = "El autor debe tener entre 3 y 50 caracteres")
    @Schema(description = "Nombre del autor del libro", example = "Miguel de Cervantes", required = true, minLength = 3, maxLength = 50)
    private String author;
    
    @NotBlank(message = "El ISBN es requerido")
    @Pattern(regexp = "^(978|979)[0-9]{10}$", message = "El ISBN debe tener 13 dígitos y comenzar con 978 o 979")
    @Schema(description = "ISBN del libro (13 dígitos, debe comenzar con 978 o 979)", example = "9780123456789", required = true, pattern = "^(978|979)[0-9]{10}$")
    private String isbn;
    
    @NotNull(message = "La fecha de publicación es requerida")
    @PastOrPresent(message = "La fecha de publicación debe ser anterior o igual a la fecha actual")
    @Schema(description = "Fecha de publicación del libro", example = "1605-01-16", required = true)
    private LocalDate publicationDate;
    
    @NotNull(message = "El precio es requerido")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @Schema(description = "Precio del libro", example = "25.99", required = true, minimum = "0.01")
    private BigDecimal price;
    
    @NotNull(message = "El estado es requerido")
    @Schema(description = "Indica si el libro está disponible", example = "true", required = true)
    private boolean available;
}
