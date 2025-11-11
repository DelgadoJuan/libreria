package com.juan.libreria.domain.port.input;

import java.util.UUID;

/**
 * Puerto de entrada (Input Port) para eliminar un libro.
 * Define el contrato que deben implementar los casos de uso de eliminación de libros.
 * 
 * @author Juan
 * @version 1.0
 */
public interface IDeleteBookInputPort {
    
    /**
     * Elimina un libro del sistema por su identificador único.
     * 
     * @param id UUID del libro a eliminar
     * @throws com.juan.libreria.domain.exception.BookNotFoundException si el libro no existe
     */
    void deleteBookById(UUID id);
}
