package com.juan.libreria.infrastructure.database.adapter;

import java.util.UUID;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.juan.libreria.domain.repository.BookRepositoryPort;
import com.juan.libreria.infrastructure.database.mapper.BookEntityMapper;
import com.juan.libreria.infrastructure.database.repository.BookJpaRepository;

import lombok.RequiredArgsConstructor;

import com.juan.libreria.domain.exception.BookNotFoundException;
import com.juan.libreria.domain.model.Book;
import org.springframework.stereotype.Component;

/**
 * Adaptador de persistencia que implementa el puerto de salida BookRepositoryPort.
 * Se encarga de adaptar las operaciones del dominio a las operaciones de JPA.
 * Convierte entre entidades de dominio (Book) y entidades de persistencia (BookEntity).
 * 
 * @author Juan
 * @version 1.0
 */
@RequiredArgsConstructor
@Component
public class BookRepositoryAdapter implements BookRepositoryPort {
    private final BookJpaRepository bookJpaRepository;
    private final BookEntityMapper bookEntityMapper;

    /**
     * {@inheritDoc}
     */
    @Override
    public Book findBookById(UUID id) {
        return bookEntityMapper.toBook(bookJpaRepository.findBookById(id)
            .orElseThrow(() -> new BookNotFoundException("Libro no encontrado")));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Book saveBook(Book book) {
        return bookEntityMapper.toBook(bookJpaRepository.save(bookEntityMapper.toBookEntity(book)));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteBookById(UUID id) {
        bookJpaRepository.deleteById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Book> findAllBooks() {
        return bookJpaRepository.findAll().stream().map(bookEntityMapper::toBook).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Book updateBook(Book book) {
        return bookEntityMapper.toBook(bookJpaRepository.save(bookEntityMapper.toBookEntity(book)));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Book> findBookByIsbn(String isbn) {
        return bookJpaRepository.findBookByIsbn(isbn)
            .map(bookEntityMapper::toBook);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Book findBookByTitle(String title) {
        return bookEntityMapper.toBook(bookJpaRepository.findBookByTitle(title).orElseThrow(() -> new BookNotFoundException("Libro no encontrado")));
    }
}