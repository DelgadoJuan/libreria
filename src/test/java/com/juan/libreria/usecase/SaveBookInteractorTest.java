package com.juan.libreria.usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.DisplayName;
import org.mockito.junit.jupiter.MockitoExtension;

import com.juan.libreria.domain.repository.BookRepositoryPort;
import com.juan.libreria.domain.model.Book;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import com.juan.libreria.domain.exception.BookAlreadyExist;

@ExtendWith(MockitoExtension.class)
public class SaveBookInteractorTest {
    @Mock
    private BookRepositoryPort bookRepositoryPort;
    @InjectMocks
    private SaveBookInteractor saveBookInteractor;
    
    @Test
    @DisplayName("Should save a book")
    void saveBook() {
        Book book = new Book(null, "Titulo", "Autor", "9780123456789",
            LocalDate.now(), new BigDecimal("10.00"), true);

        when(bookRepositoryPort.findBookByIsbn("9780123456789"))
            .thenReturn(Optional.empty());

        when(bookRepositoryPort.saveBook(book))
            .thenReturn(new Book(UUID.randomUUID(), book.getTitle(), book.getAuthor(),
                book.getIsbn(), book.getPublicationDate(), book.getPrice(), book.isAvailable()));

        // Act
        Book savedBook = saveBookInteractor.saveBook(book);

        // Assert
        assertNotNull(savedBook.getId());
        verify(bookRepositoryPort).findBookByIsbn("9780123456789");
        verify(bookRepositoryPort).saveBook(book);
        verifyNoMoreInteractions(bookRepositoryPort);
    }

    @Test
    @DisplayName("Should throw BookAlreadyExist when book already exists")
    void shouldThrowBookAlreadyExistWhenBookAlreadyExists() {
        Book book = new Book(null, "Titulo", "Autor", "9780123456789",
            LocalDate.now(), new BigDecimal("10.00"), true);

        when(bookRepositoryPort.findBookByIsbn("9780123456789"))
            .thenReturn(Optional.of(book));

        assertThrows(BookAlreadyExist.class, () -> saveBookInteractor.saveBook(book));
        verify(bookRepositoryPort).findBookByIsbn("9780123456789");
        verifyNoMoreInteractions(bookRepositoryPort);
    }
}
