package com.juan.libreria.infrastructure.controller;

import com.juan.libreria.infrastructure.web.controller.BookController;
import com.juan.libreria.infrastructure.web.mapper.BookDtoMapper;
import com.juan.libreria.domain.port.input.IFindAllBooksInputPort;
import com.juan.libreria.domain.port.input.IFindBookInputPort;
import com.juan.libreria.domain.port.input.ISaveBookInputPort;
import com.juan.libreria.domain.port.input.IDeleteBookInputPort;
import com.juan.libreria.domain.port.input.IUpdateBookInputPort;
import com.juan.libreria.domain.model.Book;
import com.juan.libreria.infrastructure.web.dto.BookResponseDto;
import com.juan.libreria.domain.exception.BookNotFoundException;
import com.juan.libreria.domain.exception.BookAlreadyExist;
import java.util.UUID;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;
import com.juan.libreria.infrastructure.web.dto.BookRequestDto;
import org.springframework.http.MediaType;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;

@WebMvcTest(BookController.class)
@ExtendWith(MockitoExtension.class)
public class BookControllerTest {
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @MockitoBean
    private IFindBookInputPort findBookInputPort;
    @MockitoBean
    private ISaveBookInputPort saveBookInputPort;
    @MockitoBean
    private IDeleteBookInputPort deleteBookInputPort;
    @MockitoBean
    private IUpdateBookInputPort updateBookInputPort;
    @MockitoBean
    private IFindAllBooksInputPort findAllBooksInputPort;
    @MockitoBean
    private BookDtoMapper bookDtoMapper;

    @Test
    @DisplayName("Should return a book by id")
    void getBookById_returnsWrappedApiResponse() throws Exception {
        UUID id = UUID.randomUUID();
        LocalDate publicationDate = LocalDate.now();
        Book domain = new Book(id, "Titulo", "Autor", "9780123456789",
                               publicationDate, new BigDecimal("10.00"), true);
        BookResponseDto dto = new BookResponseDto(id, "Titulo", "Autor", "9780123456789",
                                                  publicationDate, new BigDecimal("10.00"), true);

        when(findBookInputPort.findBookById(id)).thenReturn(domain);
        when(bookDtoMapper.toBookResponseDto(domain)).thenReturn(dto);

        mockMvc.perform(get("/books/{id}", id))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.success").value(true))
               .andExpect(jsonPath("$.data.id").value(id.toString()))
               .andExpect(jsonPath("$.data.title").value("Titulo"))
               .andExpect(jsonPath("$.data.author").value("Autor"))
               .andExpect(jsonPath("$.data.isbn").value("9780123456789"))
               .andExpect(jsonPath("$.data.publicationDate").value(publicationDate.toString()))
               .andExpect(jsonPath("$.data.price").value(10.00))
               .andExpect(jsonPath("$.data.available").value(true))
               .andExpect(jsonPath("$.message").value("Libro encontrado exitosamente"))
               .andExpect(jsonPath("$.error").doesNotExist());

        verify(findBookInputPort).findBookById(id);
        verify(bookDtoMapper).toBookResponseDto(domain);
    }

    @Test
    @DisplayName("Should return 404 when book not found")
    void getBookById_whenNotFound_returns404() throws Exception {
        UUID id = UUID.randomUUID();
        when(findBookInputPort.findBookById(id))
            .thenThrow(new BookNotFoundException("Libro no encontrado"));

        mockMvc.perform(get("/books/{id}", id))
               .andExpect(status().isNotFound())
               .andExpect(jsonPath("$.success").value(false))
               .andExpect(jsonPath("$.error").value("BOOK_NOT_FOUND"))
               .andExpect(jsonPath("$.message").value("Libro no encontrado"))
               .andExpect(jsonPath("$.data").doesNotExist());

        verify(findBookInputPort).findBookById(id);
    }

    @Test
    @DisplayName("Should return all books")
    void getAllBooks() throws Exception {
        List<Book> books = new ArrayList<>();
        Book book1 = new Book(UUID.randomUUID(), "Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        Book book2 = new Book(UUID.randomUUID(), "Titulo 2", "Autor 2", "9780123456788", LocalDate.now(), new BigDecimal("15.00"), true);
        books.add(book1);
        books.add(book2);
        
        BookResponseDto dto1 = new BookResponseDto(book1.getId(), "Titulo", "Autor", "9780123456789", book1.getPublicationDate(), new BigDecimal("10.00"), true);
        BookResponseDto dto2 = new BookResponseDto(book2.getId(), "Titulo 2", "Autor 2", "9780123456788", book2.getPublicationDate(), new BigDecimal("15.00"), true);
        
        when(findAllBooksInputPort.findAllBooks()).thenReturn(books);
        when(bookDtoMapper.toBookResponseDto(book1)).thenReturn(dto1);
        when(bookDtoMapper.toBookResponseDto(book2)).thenReturn(dto2);
        
        mockMvc.perform(get("/books"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.success").value(true))
               .andExpect(jsonPath("$.data").isArray())
               .andExpect(jsonPath("$.data.length()").value(2))
               .andExpect(jsonPath("$.message").value("Libros encontrados exitosamente"));
        
        verify(findAllBooksInputPort).findAllBooks();
        verify(bookDtoMapper).toBookResponseDto(book1);
        verify(bookDtoMapper).toBookResponseDto(book2);
    }

    @Test
    @DisplayName("Should return empty list when no books exist")
    void getAllBooks_whenEmpty_returnsEmptyList() throws Exception {
        when(findAllBooksInputPort.findAllBooks()).thenReturn(new ArrayList<>());
        
        mockMvc.perform(get("/books"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.success").value(true))
               .andExpect(jsonPath("$.data").isArray())
               .andExpect(jsonPath("$.data.length()").value(0))
               .andExpect(jsonPath("$.message").value("Libros encontrados exitosamente"));
        
        verify(findAllBooksInputPort).findAllBooks();
    }

    @Test
    @DisplayName("Should save a book")
    void saveBook() throws Exception {
        UUID savedId = UUID.randomUUID();
        LocalDate publicationDate = LocalDate.now();
        BookRequestDto requestDto = new BookRequestDto("Titulo", "Autor", "9780123456789", publicationDate, new BigDecimal("10.00"), true);
        Book domainInput = new Book(null, "Titulo", "Autor", "9780123456789", publicationDate, new BigDecimal("10.00"), true);
        Book domainSaved = new Book(savedId, "Titulo", "Autor", "9780123456789", publicationDate, new BigDecimal("10.00"), true);
        BookResponseDto dto = new BookResponseDto(savedId, "Titulo", "Autor", "9780123456789", publicationDate, new BigDecimal("10.00"), true);
        
        when(bookDtoMapper.toBook(any(BookRequestDto.class))).thenReturn(domainInput);
        when(saveBookInputPort.saveBook(domainInput)).thenReturn(domainSaved);
        when(bookDtoMapper.toBookResponseDto(domainSaved)).thenReturn(dto);
        
        mockMvc.perform(post("/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.success").value(true))
               .andExpect(jsonPath("$.data.id").value(savedId.toString()))
               .andExpect(jsonPath("$.data.title").value("Titulo"))
               .andExpect(jsonPath("$.data.author").value("Autor"))
               .andExpect(jsonPath("$.data.isbn").value("9780123456789"))
               .andExpect(jsonPath("$.data.price").value(10.00))
               .andExpect(jsonPath("$.data.available").value(true))
               .andExpect(jsonPath("$.message").value("Libro creado exitosamente"));
        
        verify(bookDtoMapper).toBook(any(BookRequestDto.class));
        verify(saveBookInputPort).saveBook(domainInput);
        verify(bookDtoMapper).toBookResponseDto(domainSaved);
    }

    @Test
    @DisplayName("Should return 400 when book already exists")
    void saveBook_whenAlreadyExists_returns400() throws Exception {
        BookRequestDto requestDto = new BookRequestDto("Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        Book domainInput = new Book(null, "Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        
        when(bookDtoMapper.toBook(any(BookRequestDto.class))).thenReturn(domainInput);
        when(saveBookInputPort.saveBook(domainInput))
            .thenThrow(new BookAlreadyExist("Ya existe un libro con el ISBN: 9780123456789"));
        
        mockMvc.perform(post("/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
               .andExpect(status().isBadRequest())
               .andExpect(jsonPath("$.success").value(false))
               .andExpect(jsonPath("$.error").value("BOOK_ALREADY_EXISTS"))
               .andExpect(jsonPath("$.message").value("Ya existe un libro con el ISBN: 9780123456789"));
        
        verify(bookDtoMapper).toBook(any(BookRequestDto.class));
        verify(saveBookInputPort).saveBook(domainInput);
    }

    @Test
    @DisplayName("Should return 400 when validation fails")
    void saveBook_whenValidationFails_returns400() throws Exception {
        BookRequestDto invalidDto = new BookRequestDto("", "Au", "123", LocalDate.now().plusDays(1), new BigDecimal("-1"), true);
        
        mockMvc.perform(post("/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDto)))
               .andExpect(status().isBadRequest())
               .andExpect(jsonPath("$.success").value(false))
               .andExpect(jsonPath("$.error").value("VALIDATION_ERROR"));
    }

    @Test
    @DisplayName("Should delete a book by id")
    void deleteBookById() throws Exception {
        UUID id = UUID.randomUUID();
        
        mockMvc.perform(delete("/books/{id}", id))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.success").value(true))
               .andExpect(jsonPath("$.message").value("Libro eliminado exitosamente"))
               .andExpect(jsonPath("$.data").doesNotExist());
        
        verify(deleteBookInputPort).deleteBookById(id);
    }

    @Test
    @DisplayName("Should return 404 when deleting non-existent book")
    void deleteBookById_whenNotFound_returns404() throws Exception {
        UUID id = UUID.randomUUID();
        org.mockito.Mockito.doThrow(new BookNotFoundException("Libro no encontrado"))
            .when(deleteBookInputPort).deleteBookById(id);
        
        mockMvc.perform(delete("/books/{id}", id))
               .andExpect(status().isNotFound())
               .andExpect(jsonPath("$.success").value(false))
               .andExpect(jsonPath("$.error").value("BOOK_NOT_FOUND"))
               .andExpect(jsonPath("$.message").value("Libro no encontrado"));
        
        verify(deleteBookInputPort).deleteBookById(id);
    }

    @Test
    @DisplayName("Should update a book")
    void updateBook() throws Exception {
        UUID id = UUID.randomUUID();
        LocalDate publicationDate = LocalDate.now();
        BookRequestDto requestDto = new BookRequestDto("Titulo Actualizado", "Autor Actualizado", "9780123456789", publicationDate, new BigDecimal("15.00"), false);
        Book domainInput = new Book(null, "Titulo Actualizado", "Autor Actualizado", "9780123456789", publicationDate, new BigDecimal("15.00"), false);
        Book domainUpdated = new Book(id, "Titulo Actualizado", "Autor Actualizado", "9780123456789", publicationDate, new BigDecimal("15.00"), false);
        BookResponseDto dto = new BookResponseDto(id, "Titulo Actualizado", "Autor Actualizado", "9780123456789", publicationDate, new BigDecimal("15.00"), false);
        
        when(bookDtoMapper.toBook(any(BookRequestDto.class))).thenReturn(domainInput);
        when(updateBookInputPort.updateBook(id, domainInput)).thenReturn(domainUpdated);
        when(bookDtoMapper.toBookResponseDto(domainUpdated)).thenReturn(dto);
        
        mockMvc.perform(put("/books/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.success").value(true))
               .andExpect(jsonPath("$.data.id").value(id.toString()))
               .andExpect(jsonPath("$.data.title").value("Titulo Actualizado"))
               .andExpect(jsonPath("$.data.author").value("Autor Actualizado"))
               .andExpect(jsonPath("$.data.price").value(15.00))
               .andExpect(jsonPath("$.data.available").value(false))
               .andExpect(jsonPath("$.message").value("Libro actualizado exitosamente"));
        
        verify(bookDtoMapper).toBook(any(BookRequestDto.class));
        verify(updateBookInputPort).updateBook(id, domainInput);
        verify(bookDtoMapper).toBookResponseDto(domainUpdated);
    }

    @Test
    @DisplayName("Should return 404 when updating non-existent book")
    void updateBook_whenNotFound_returns404() throws Exception {
        UUID id = UUID.randomUUID();
        BookRequestDto requestDto = new BookRequestDto("Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        Book domainInput = new Book(null, "Titulo", "Autor", "9780123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        
        when(bookDtoMapper.toBook(any(BookRequestDto.class))).thenReturn(domainInput);
        when(updateBookInputPort.updateBook(id, domainInput))
            .thenThrow(new BookNotFoundException("Libro no encontrado"));
        
        mockMvc.perform(put("/books/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
               .andExpect(status().isNotFound())
               .andExpect(jsonPath("$.success").value(false))
               .andExpect(jsonPath("$.error").value("BOOK_NOT_FOUND"));
        
        verify(bookDtoMapper).toBook(any(BookRequestDto.class));
        verify(updateBookInputPort).updateBook(id, domainInput);
    }

    @Test
    @DisplayName("Should return 400 when ISBN is duplicated on update")
    void updateBook_whenIsbnDuplicated_returns400() throws Exception {
        UUID id = UUID.randomUUID();
        BookRequestDto requestDto = new BookRequestDto("Titulo", "Autor", "9790123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        Book domainInput = new Book(null, "Titulo", "Autor", "9790123456789", LocalDate.now(), new BigDecimal("10.00"), true);
        
        when(bookDtoMapper.toBook(any(BookRequestDto.class))).thenReturn(domainInput);
        when(updateBookInputPort.updateBook(id, domainInput))
            .thenThrow(new BookAlreadyExist("Ya existe un libro con el ISBN: 9790123456789"));
        
        mockMvc.perform(put("/books/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
               .andExpect(status().isBadRequest())
               .andExpect(jsonPath("$.success").value(false))
               .andExpect(jsonPath("$.error").value("BOOK_ALREADY_EXISTS"));
        
        verify(bookDtoMapper).toBook(any(BookRequestDto.class));
        verify(updateBookInputPort).updateBook(id, domainInput);
    }
}
