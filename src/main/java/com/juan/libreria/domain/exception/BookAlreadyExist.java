package com.juan.libreria.domain.exception;

/**
 * Excepción de dominio que se lanza cuando se intenta crear o actualizar un libro
 * con un ISBN que ya existe en el sistema.
 * 
 * @author Juan
 * @version 1.0
 */
public class BookAlreadyExist extends RuntimeException {
    
    /**
     * Construye una nueva excepción con el mensaje especificado.
     * 
     * @param message Mensaje descriptivo del error
     */
    public BookAlreadyExist(String message) {
        super(message);
    }
}
