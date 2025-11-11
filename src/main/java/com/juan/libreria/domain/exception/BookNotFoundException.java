package com.juan.libreria.domain.exception;

/**
 * Excepción de dominio que se lanza cuando un libro no se encuentra en el sistema.
 * 
 * @author Juan
 * @version 1.0
 */
public class BookNotFoundException extends RuntimeException {
    
    /**
     * Construye una nueva excepción con el mensaje especificado.
     * 
     * @param message Mensaje descriptivo del error
     */
    public BookNotFoundException(String message) {
        super(message);
    }
}
