package com.juan.libreria.usecase;

import com.juan.libreria.domain.model.Book;
import com.juan.libreria.domain.port.input.IFindBookInputPort;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import com.juan.libreria.domain.repository.BookRepositoryPort;
import org.springframework.stereotype.Component;

/**
 * Caso de uso para buscar un libro por su ID.
 * Implementa la lógica de negocio para obtener un libro específico.
 * 
 * @author Juan
 * @version 1.0
 */
@RequiredArgsConstructor
@Component
public class FindBookInteractor implements IFindBookInputPort {

    private final BookRepositoryPort bookRepositoryPort;

    /**
     * Busca un libro por su identificador único.
     * 
     * @param id UUID del libro a buscar
     * @return El libro encontrado
     * @throws com.juan.libreria.domain.exception.BookNotFoundException si el libro no existe
     */
    @Override
    public Book findBookById(UUID id) {
        return bookRepositoryPort.findBookById(id);
    }
}
