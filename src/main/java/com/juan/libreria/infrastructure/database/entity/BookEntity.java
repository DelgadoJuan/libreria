package com.juan.libreria.infrastructure.database.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.util.UUID;
import java.time.LocalDate;
import java.math.BigDecimal;
import jakarta.persistence.Column;

/**
 * Entidad JPA que representa un libro en la base de datos.
 * Esta clase está en la capa de infraestructura y contiene las anotaciones de JPA.
 * 
 * @author Juan
 * @version 1.0
 */
@Entity
@Table(name = "book")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookEntity {
    
    /**
     * Identificador único del libro (UUID).
     * Se genera automáticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    /**
     * Título del libro.
     */
    @Column(name = "title")
    private String title;
    
    /**
     * Nombre del autor del libro.
     */
    @Column(name = "author")
    private String author;
    
    /**
     * ISBN del libro (13 dígitos).
     */
    @Column(name = "isbn")
    private String isbn;
    
    /**
     * Fecha de publicación del libro.
     */
    @Column(name = "publication_date")
    private LocalDate publicationDate;
    
    /**
     * Precio del libro.
     */
    @Column(name = "price")
    private BigDecimal price;
    
    /**
     * Indica si el libro está disponible.
     * Valor por defecto: true
     */
    @Column(name = "available")
    private boolean available = true;
}
