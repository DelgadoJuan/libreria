package com.juan.libreria.domain.port.input;

import com.juan.libreria.domain.model.Book;
import java.util.UUID;

/**
 * Puerto de entrada (Input Port) para actualizar un libro existente.
 * Define el contrato que deben implementar los casos de uso de actualización de libros.
 * 
 * @author Juan
 * @version 1.0
 */
public interface IUpdateBookInputPort {
    
    /**
     * Actualiza un libro existente en el sistema.
     * 
     * @param id UUID del libro a actualizar
     * @param book Libro con los nuevos datos
     * @return El libro actualizado
     * @throws com.juan.libreria.domain.exception.BookNotFoundException si el libro no existe
     * @throws com.juan.libreria.domain.exception.BookAlreadyExist si el nuevo ISBN ya está en uso por otro libro
     */
    Book updateBook(UUID id, Book book);
}
