package com.juan.libreria.infrastructure.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.juan.libreria.infrastructure.database.entity.BookEntity;

import java.util.UUID;
import java.util.Optional;

/**
 * Repositorio JPA para operaciones de persistencia de BookEntity.
 * Extiende JpaRepository para proporcionar operaciones CRUD básicas.
 * 
 * @author Juan
 * @version 1.0
 */
@Repository
public interface BookJpaRepository extends JpaRepository<BookEntity, UUID> {
    
    /**
     * Busca un libro por su identificador único.
     * 
     * @param id UUID del libro a buscar
     * @return Optional con la entidad si existe, vacío si no existe
     */
    Optional<BookEntity> findBookById(UUID id);
    
    /**
     * Busca un libro por su ISBN.
     * 
     * @param isbn ISBN del libro a buscar
     * @return Optional con la entidad si existe, vacío si no existe
     */
    Optional<BookEntity> findBookByIsbn(String isbn);
    
    /**
     * Busca un libro por su título.
     * 
     * @param title Título del libro a buscar
     * @return Optional con la entidad si existe, vacío si no existe
     */
    Optional<BookEntity> findBookByTitle(String title);
}
