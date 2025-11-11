package com.juan.libreria.usecase;

import com.juan.libreria.domain.repository.BookRepositoryPort;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import java.util.UUID;
import com.juan.libreria.domain.port.input.IDeleteBookInputPort;

/**
 * Interactor para eliminar un libro.
 * Contiene la lógica de negocio: valida que el libro exista antes de eliminarlo.
 */
@RequiredArgsConstructor
@Component
public class DeleteBookInteractor implements IDeleteBookInputPort {
    private final BookRepositoryPort bookRepositoryPort;

    @Override
    public void deleteBookById(UUID id) {
        // Validar que el libro existe antes de eliminar
        // Si no existe, findBookById lanzará BookNotFoundException
        bookRepositoryPort.findBookById(id);
        
        // Si llegamos aquí, el libro existe, proceder a eliminar
        bookRepositoryPort.deleteBookById(id);
    }
}
