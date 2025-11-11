package com.juan.libreria.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Modelo de dominio que representa un libro.
 * Esta clase contiene la lógica de negocio y no tiene dependencias de frameworks.
 * 
 * @author Juan
 * @version 1.0
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Book {
    /**
     * Identificador único del libro (UUID).
     */
    private UUID id;
    
    /**
     * Título del libro.
     */
    private String title;
    
    /**
     * Nombre del autor del libro.
     */
    private String author;
    
    /**
     * ISBN del libro (13 dígitos, debe comenzar con 978 o 979).
     */
    private String isbn;
    
    /**
     * Fecha de publicación del libro.
     */
    private LocalDate publicationDate;
    
    /**
     * Precio del libro.
     */
    private BigDecimal price;
    
    /**
     * Indica si el libro está disponible para préstamo o venta.
     */
    private boolean available;
}
