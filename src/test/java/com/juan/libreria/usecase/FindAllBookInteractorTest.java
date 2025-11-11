package com.juan.libreria.usecase;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;
import java.time.LocalDate;
import java.math.BigDecimal;
import com.juan.libreria.domain.repository.BookRepositoryPort;
import com.juan.libreria.domain.model.Book;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class FindAllBookInteractorTest {
    @Mock
    private BookRepositoryPort bookRepositoryPort;
    @InjectMocks
    private FindAllBookInteractor findAllBookInteractor;

    @Test
    @DisplayName("Should return all books")
    void findAllBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book(UUID.randomUUID(), "Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true));
        books.add(new Book(UUID.randomUUID(), "Titulo 2", "Autor 2", "9780123456788", LocalDate.now(), new BigDecimal("15.00"), true));
        when(bookRepositoryPort.findAllBooks()).thenReturn(books);
        List<Book> foundBooks = findAllBookInteractor.findAllBooks();
        assertEquals(books, foundBooks);
        verify(bookRepositoryPort).findAllBooks();
        verifyNoMoreInteractions(bookRepositoryPort);
    }

    @Test
    @DisplayName("Should return empty list when no books exist")
    void findAllBooks_whenNoBooks_thenReturnsEmptyList() {
        List<Book> emptyList = new ArrayList<>();
        when(bookRepositoryPort.findAllBooks()).thenReturn(emptyList);
        List<Book> foundBooks = findAllBookInteractor.findAllBooks();
        assertEquals(emptyList, foundBooks);
        assertEquals(0, foundBooks.size());
        verify(bookRepositoryPort).findAllBooks();
        verifyNoMoreInteractions(bookRepositoryPort);
    }
}
