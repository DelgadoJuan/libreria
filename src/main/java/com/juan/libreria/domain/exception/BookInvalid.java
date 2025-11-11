package com.juan.libreria.domain.exception;

/**
 * Excepción de dominio que se lanza cuando los datos de un libro son inválidos
 * según las reglas de negocio.
 * 
 * @author Juan
 * @version 1.0
 */
public class BookInvalid extends RuntimeException {
    
    /**
     * Construye una nueva excepción con el mensaje especificado.
     * 
     * @param message Mensaje descriptivo del error
     */
    public BookInvalid(String message) {
        super(message);
    }
}
