package com.juan.libreria.domain.port.input;

import com.juan.libreria.domain.model.Book;
import java.util.UUID;

/**
 * Puerto de entrada (Input Port) para buscar un libro por su ID.
 * Define el contrato que deben implementar los casos de uso de búsqueda de libros.
 * 
 * @author Juan
 * @version 1.0
 */
public interface IFindBookInputPort {
    
    /**
     * Busca un libro por su identificador único.
     * 
     * @param id UUID del libro a buscar
     * @return El libro encontrado
     * @throws com.juan.libreria.domain.exception.BookNotFoundException si el libro no existe
     */
    Book findBookById(UUID id);
}