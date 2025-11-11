package com.juan.libreria.usecase;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.UUID;
import com.juan.libreria.domain.repository.BookRepositoryPort;
import com.juan.libreria.domain.model.Book;
import java.time.LocalDate;
import java.math.BigDecimal;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.junit.jupiter.api.Assertions.assertThrows;
import com.juan.libreria.domain.exception.BookAlreadyExist;
import com.juan.libreria.domain.exception.BookNotFoundException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class UpdateBookInteractorTest {
    @Mock
    private BookRepositoryPort bookRepositoryPort;
    @InjectMocks
    private UpdateBookInteractor updateBookInteractor;

    @Test
    @DisplayName("Should update a book keeping same ISBN without extra lookup")
    void updateBook_sameIsbn() {
        UUID id = UUID.randomUUID();
        Book existingBook = new Book(id, "Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        Book updates = new Book(null, "Titulo actualizado", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("12.00"), false);

        when(bookRepositoryPort.findBookById(id)).thenReturn(existingBook);
        when(bookRepositoryPort.updateBook(existingBook)).thenReturn(existingBook);

        Book updatedBook = updateBookInteractor.updateBook(id, updates);

        assertEquals(existingBook, updatedBook);
        verify(bookRepositoryPort).findBookById(id);
        verify(bookRepositoryPort).updateBook(existingBook);
        verifyNoMoreInteractions(bookRepositoryPort);
    }

    @Test
    @DisplayName("Should validate ISBN uniqueness when ISBN changes")
    void updateBook_isbnChangesValidatesUniqueness() {
        UUID id = UUID.randomUUID();
        Book existingBook = new Book(id, "Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        Book updates = new Book(null, "Titulo", "Autor", "9790123456789", LocalDate.now(), new BigDecimal("10.00"), true);

        when(bookRepositoryPort.findBookById(id)).thenReturn(existingBook);
        when(bookRepositoryPort.findBookByIsbn("9790123456789")).thenReturn(Optional.empty());
        when(bookRepositoryPort.updateBook(existingBook)).thenReturn(existingBook);

        Book updatedBook = updateBookInteractor.updateBook(id, updates);

        assertEquals(existingBook, updatedBook);
        verify(bookRepositoryPort).findBookById(id);
        verify(bookRepositoryPort).findBookByIsbn("9790123456789");
        verify(bookRepositoryPort).updateBook(existingBook);
        verifyNoMoreInteractions(bookRepositoryPort);
    }

    @Test
    @DisplayName("Should throw BookAlreadyExist when ISBN is duplicated")
    void shouldThrowBookAlreadyExistWhenIsbnIsDuplicated() {
        UUID id = UUID.randomUUID();
        Book existingBook = new Book(id, "Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        Book updates = new Book(null, "Titulo actualizado", "Autor actualizado", "9790123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        Book duplicated = new Book(UUID.randomUUID(), "Otro", "Autor", "9790123456789", LocalDate.now(), new BigDecimal("15.00"), true);

        when(bookRepositoryPort.findBookById(id)).thenReturn(existingBook);
        when(bookRepositoryPort.findBookByIsbn("9790123456789")).thenReturn(Optional.of(duplicated));

        assertThrows(BookAlreadyExist.class, () -> updateBookInteractor.updateBook(id, updates));

        verify(bookRepositoryPort).findBookById(id);
        verify(bookRepositoryPort).findBookByIsbn("9790123456789");
        verifyNoMoreInteractions(bookRepositoryPort);
    }

    @Test
    @DisplayName("Should throw BookNotFoundException when book does not exist")
    void shouldThrowBookNotFoundExceptionWhenBookDoesNotExist() {
        UUID id = UUID.randomUUID();
        Book updates = new Book(null, "Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true);

        when(bookRepositoryPort.findBookById(id))
            .thenThrow(new BookNotFoundException("Libro no encontrado"));

        assertThrows(BookNotFoundException.class, () -> updateBookInteractor.updateBook(id, updates));

        verify(bookRepositoryPort).findBookById(id);
        verifyNoMoreInteractions(bookRepositoryPort);
    }
}
