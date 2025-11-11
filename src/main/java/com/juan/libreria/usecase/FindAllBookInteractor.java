package com.juan.libreria.usecase;

import com.juan.libreria.domain.repository.BookRepositoryPort;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.juan.libreria.domain.port.input.IFindAllBooksInputPort;
import com.juan.libreria.domain.model.Book;
import java.util.List;

/**
 * Caso de uso para obtener todos los libros del sistema.
 * Implementa la lógica de negocio para listar todos los libros registrados.
 * 
 * @author Juan
 * @version 1.0
 */
@RequiredArgsConstructor
@Component
public class FindAllBookInteractor implements IFindAllBooksInputPort {
    private final BookRepositoryPort bookRepositoryPort;
    
    /**
     * Obtiene todos los libros del sistema.
     * 
     * @return Lista de todos los libros registrados
     */
    @Override
    public List<Book> findAllBooks() {
        return bookRepositoryPort.findAllBooks();
    }
}
