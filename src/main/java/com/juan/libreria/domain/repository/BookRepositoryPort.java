package com.juan.libreria.domain.repository;

import com.juan.libreria.domain.model.Book;
import java.util.UUID;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida (Output Port) para operaciones de persistencia de libros.
 * Define el contrato que deben implementar los adaptadores de persistencia.
 * 
 * @author Juan
 * @version 1.0
 */
public interface BookRepositoryPort {
    
    /**
     * Busca un libro por su identificador único.
     * 
     * @param id UUID del libro a buscar
     * @return El libro encontrado
     * @throws com.juan.libreria.domain.exception.BookNotFoundException si el libro no existe
     */
    Book findBookById(UUID id);
    
    /**
     * Guarda un nuevo libro en el repositorio.
     * 
     * @param book Libro a guardar
     * @return El libro guardado con su ID asignado
     */
    Book saveBook(Book book);
    
    /**
     * Elimina un libro del repositorio por su identificador.
     * 
     * @param id UUID del libro a eliminar
     */
    void deleteBookById(UUID id);
    
    /**
     * Obtiene todos los libros del repositorio.
     * 
     * @return Lista de todos los libros
     */
    List<Book> findAllBooks();
    
    /**
     * Actualiza un libro existente en el repositorio.
     * 
     * @param book Libro con los datos actualizados
     * @return El libro actualizado
     */
    Book updateBook(Book book);
    
    /**
     * Busca un libro por su ISBN.
     * 
     * @param isbn ISBN del libro a buscar
     * @return Optional con el libro si existe, vacío si no existe
     */
    Optional<Book> findBookByIsbn(String isbn);
    
    /**
     * Busca un libro por su título.
     * 
     * @param title Título del libro a buscar
     * @return El libro encontrado
     * @throws com.juan.libreria.domain.exception.BookNotFoundException si el libro no existe
     */
    Book findBookByTitle(String title);
}
