package com.juan.libreria.domain.port.input;

import com.juan.libreria.domain.model.Book;

/**
 * Puerto de entrada (Input Port) para guardar un nuevo libro.
 * Define el contrato que deben implementar los casos de uso de creación de libros.
 * 
 * @author Juan
 * @version 1.0
 */
public interface ISaveBookInputPort {
    
    /**
     * Guarda un nuevo libro en el sistema.
     * 
     * @param book Libro a guardar
     * @return El libro guardado con su ID asignado
     * @throws com.juan.libreria.domain.exception.BookAlreadyExist si ya existe un libro con el mismo ISBN
     */
    Book saveBook(Book book);
}
