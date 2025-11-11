package com.juan.libreria.usecase;

import com.juan.libreria.domain.repository.BookRepositoryPort;
import com.juan.libreria.domain.model.Book;
import java.util.UUID;
import java.time.LocalDate;
import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.DisplayName;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import com.juan.libreria.domain.exception.BookNotFoundException;

@ExtendWith(MockitoExtension.class)
public class FindBookInteractorTest {
    @Mock
    private BookRepositoryPort bookRepositoryPort;
    @InjectMocks
    private FindBookInteractor findBookInteractor;

    @Test
    @DisplayName("Should return a book by id")
    public void shouldReturnABookById() {
        UUID id = UUID.randomUUID();
        Book book = new Book(id, "Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true);

        when(bookRepositoryPort.findBookById(id)).thenReturn(book);
        Book foundBook = findBookInteractor.findBookById(id);
        assertEquals(book, foundBook);
        verify(bookRepositoryPort).findBookById(id);
        verifyNoMoreInteractions(bookRepositoryPort);
    }

    @Test
    @DisplayName("Should throw BookNotFoundException when book not found")
    void shouldThrowBookNotFoundExceptionWhenBookNotFound() {
        UUID id = UUID.randomUUID();
        when(bookRepositoryPort.findBookById(id)).thenThrow(new BookNotFoundException("Libro no encontrado"));
        assertThrows(BookNotFoundException.class, () -> findBookInteractor.findBookById(id));
        verify(bookRepositoryPort).findBookById(id);
        verifyNoMoreInteractions(bookRepositoryPort);
    }
}
