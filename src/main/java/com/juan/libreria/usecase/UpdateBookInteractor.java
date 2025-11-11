package com.juan.libreria.usecase;

import com.juan.libreria.domain.repository.BookRepositoryPort;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.juan.libreria.domain.port.input.IUpdateBookInputPort;
import com.juan.libreria.domain.model.Book;
import java.util.UUID;
import java.util.Optional;
import com.juan.libreria.domain.exception.BookAlreadyExist;

/**
 * Caso de uso para actualizar un libro existente.
 * Implementa la lógica de negocio para actualizar un libro, validando que el ISBN no esté duplicado si se modifica.
 * 
 * @author Juan
 * @version 1.0
 */
@RequiredArgsConstructor
@Component
public class UpdateBookInteractor implements IUpdateBookInputPort {
    private final BookRepositoryPort bookRepositoryPort;

    /**
     * Actualiza un libro existente en el sistema.
     * Valida que el libro exista y que si se cambia el ISBN, no esté duplicado.
     * 
     * @param id UUID del libro a actualizar
     * @param book Libro con los nuevos datos
     * @return El libro actualizado
     * @throws com.juan.libreria.domain.exception.BookNotFoundException si el libro no existe
     * @throws BookAlreadyExist si el nuevo ISBN ya está en uso por otro libro
     */
    @Override
    public Book updateBook(UUID id, Book book) {
        // Buscar el libro existente (lanzará excepción si no existe)
        Book existingBook = bookRepositoryPort.findBookById(id);

        // Validar que si cambia el ISBN, no esté duplicado
        if (!existingBook.getIsbn().equals(book.getIsbn())) {
            Optional<Book> bookWithSameIsbn = bookRepositoryPort.findBookByIsbn(book.getIsbn());
            if (bookWithSameIsbn.isPresent()) {
                throw new BookAlreadyExist("Ya existe un libro con el ISBN: " + book.getIsbn());
            }
        }

        // Actualizar los campos del libro existente
        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setIsbn(book.getIsbn());
        existingBook.setPublicationDate(book.getPublicationDate());
        existingBook.setPrice(book.getPrice());
        existingBook.setAvailable(book.isAvailable());

        return bookRepositoryPort.updateBook(existingBook);
    }
}
