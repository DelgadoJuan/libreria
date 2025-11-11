package com.juan.libreria.infrastructure.database.mapper;

import org.mapstruct.Mapper;
import com.juan.libreria.domain.model.Book;
import com.juan.libreria.infrastructure.database.entity.BookEntity;

/**
 * Mapper para convertir entre objetos de dominio (Book) y entidades de persistencia (BookEntity).
 * Utiliza MapStruct para generar la implementación automáticamente.
 * 
 * @author Juan
 * @version 1.0
 */
@Mapper(componentModel = "spring")
public interface BookEntityMapper {
    
    /**
     * Convierte un objeto de dominio Book a una entidad de persistencia BookEntity.
     * 
     * @param book Libro del dominio
     * @return Entidad de persistencia
     */
    BookEntity toBookEntity(Book book);
    
    /**
     * Convierte una entidad de persistencia BookEntity a un objeto de dominio Book.
     * 
     * @param entity Entidad de persistencia
     * @return Libro del dominio
     */
    Book toBook(BookEntity entity);
}
