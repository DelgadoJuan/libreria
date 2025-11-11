package com.juan.libreria.infrastructure.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.juan.libreria.domain.model.Book;
import com.juan.libreria.infrastructure.web.dto.BookRequestDto;
import com.juan.libreria.infrastructure.web.dto.BookResponseDto;

/**
 * Mapper para convertir entre objetos de dominio (Book) y DTOs de la capa web.
 * Utiliza MapStruct para generar la implementación automáticamente.
 * 
 * @author Juan
 * @version 1.0
 */
@Mapper(componentModel = "spring")
public interface BookDtoMapper {
    
    /**
     * Convierte un objeto de dominio Book a un BookResponseDto.
     * 
     * @param book Libro del dominio
     * @return DTO de respuesta con los datos del libro
     */
    BookResponseDto toBookResponseDto(Book book);
    
    /**
     * Convierte un BookRequestDto a un objeto de dominio Book.
     * Ignora el campo ID ya que se genera automáticamente.
     * 
     * @param bookRequestDto DTO de petición con los datos del libro
     * @return Objeto de dominio Book
     */
    @Mapping(target = "id", ignore = true)
    Book toBook(BookRequestDto bookRequestDto);
}
