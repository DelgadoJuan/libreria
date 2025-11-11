package com.juan.libreria.usecase;

import com.juan.libreria.domain.repository.BookRepositoryPort;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.juan.libreria.domain.port.input.ISaveBookInputPort;
import com.juan.libreria.domain.model.Book;
import com.juan.libreria.domain.exception.BookAlreadyExist;
import java.util.Optional;

/**
 * Caso de uso para guardar un nuevo libro.
 * Implementa la lógica de negocio para crear un libro, validando que no exista otro con el mismo ISBN.
 * 
 * @author Juan
 * @version 1.0
 */
@RequiredArgsConstructor
@Component
public class SaveBookInteractor implements ISaveBookInputPort {
    private final BookRepositoryPort bookRepositoryPort;

    /**
     * Guarda un nuevo libro en el sistema.
     * Valida que no exista otro libro con el mismo ISBN antes de guardarlo.
     * 
     * @param book Libro a guardar
     * @return El libro guardado con su ID asignado
     * @throws BookAlreadyExist si ya existe un libro con el mismo ISBN
     */
    @Override
    public Book saveBook(Book book) {
        // Validar que el libro no exista antes de guardarlo
        Optional<Book> existingBook = bookRepositoryPort.findBookByIsbn(book.getIsbn());
        if (existingBook.isPresent()) {
            throw new BookAlreadyExist("Ya existe un libro con el ISBN: " + book.getIsbn());
        }

        return bookRepositoryPort.saveBook(book);
    }
}
