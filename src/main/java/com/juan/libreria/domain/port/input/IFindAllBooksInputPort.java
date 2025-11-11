package com.juan.libreria.domain.port.input;

import java.util.List;

import com.juan.libreria.domain.model.Book;

/**
 * Puerto de entrada (Input Port) para obtener todos los libros.
 * Define el contrato que deben implementar los casos de uso de listado de libros.
 * 
 * @author Juan
 * @version 1.0
 */
public interface IFindAllBooksInputPort {
    
    /**
     * Obtiene todos los libros del sistema.
     * 
     * @return Lista de todos los libros registrados
     */
    List<Book> findAllBooks();
}
