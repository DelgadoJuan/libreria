package com.juan.libreria.infrastructure.web.controller;

import java.util.UUID;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;

import lombok.RequiredArgsConstructor;

import com.juan.libreria.infrastructure.web.mapper.BookDtoMapper;

import jakarta.validation.Valid;

import com.juan.libreria.domain.port.input.IFindBookInputPort;
import com.juan.libreria.domain.port.input.ISaveBookInputPort;
import com.juan.libreria.infrastructure.web.dto.BookResponseDto;
import com.juan.libreria.infrastructure.web.dto.ApiResponse;
import com.juan.libreria.infrastructure.web.dto.BookRequestDto;
import com.juan.libreria.domain.model.Book;
import com.juan.libreria.domain.port.input.IDeleteBookInputPort;
import com.juan.libreria.domain.port.input.IUpdateBookInputPort;
import com.juan.libreria.domain.port.input.IFindAllBooksInputPort;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Controlador REST para gestionar libros.
 * Proporciona endpoints para crear, leer, actualizar y eliminar libros.
 * 
 * @author Juan
 * @version 1.0
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/books")
@Tag(name = "Books", description = "API para gestión de libros")
public class BookController {
    private final BookDtoMapper bookDtoMapper;
    private final IFindBookInputPort findBookInteractor;
    private final ISaveBookInputPort saveBookInteractor;
    private final IDeleteBookInputPort deleteBookInteractor;
    private final IUpdateBookInputPort updateBookInteractor;
    private final IFindAllBooksInputPort findAllBooksInteractor;

    /**
     * Crea un nuevo libro en el sistema.
     * 
     * @param bookRequestDto DTO con los datos del libro a crear
     * @return Respuesta con el libro creado
     */
    @Operation(
        summary = "Crear un libro",
        description = "Crea un nuevo libro en el sistema. Valida que el ISBN no esté duplicado."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "200",
            description = "Libro creado exitosamente",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "400",
            description = "Error de validación o ISBN duplicado",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))
        )
    })
    @PostMapping
    public ApiResponse<BookResponseDto> saveBook(
            @Parameter(description = "Datos del libro a crear", required = true)
            @RequestBody @Valid BookRequestDto bookRequestDto) {
        Book book = bookDtoMapper.toBook(bookRequestDto);
        BookResponseDto bookResponseDto = bookDtoMapper.toBookResponseDto(saveBookInteractor.saveBook(book));
        return ApiResponse.success(bookResponseDto, "Libro creado exitosamente");
    }
    
    /**
     * Obtiene todos los libros del sistema.
     * 
     * @return Respuesta con la lista de libros
     */
    @Operation(
        summary = "Obtener todos los libros",
        description = "Retorna una lista con todos los libros registrados en el sistema."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "200",
            description = "Lista de libros obtenida exitosamente",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))
        )
    })
    @GetMapping
    public ApiResponse<List<BookResponseDto>> getAllBooks() {
        List<BookResponseDto> books = findAllBooksInteractor.findAllBooks().stream().map(bookDtoMapper::toBookResponseDto).collect(Collectors.toList());
        return ApiResponse.success(books, "Libros encontrados exitosamente");
    }

    /**
     * Obtiene un libro por su ID.
     * 
     * @param id UUID del libro a buscar
     * @return Respuesta con el libro encontrado
     */
    @Operation(
        summary = "Obtener un libro por ID",
        description = "Busca y retorna un libro específico utilizando su identificador único (UUID)."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "200",
            description = "Libro encontrado exitosamente",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "404",
            description = "Libro no encontrado",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))
        )
    })
    @GetMapping("/{id}")
    public ApiResponse<BookResponseDto> getBookById(
            @Parameter(description = "ID único del libro (UUID)", required = true, example = "123e4567-e89b-12d3-a456-426614174000")
            @PathVariable UUID id) {
        BookResponseDto book = bookDtoMapper.toBookResponseDto(findBookInteractor.findBookById(id));
        return ApiResponse.success(book, "Libro encontrado exitosamente");
    }

    /**
     * Elimina un libro del sistema.
     * 
     * @param id UUID del libro a eliminar
     * @return Respuesta de confirmación
     */
    @Operation(
        summary = "Eliminar un libro",
        description = "Elimina un libro del sistema utilizando su identificador único (UUID)."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "200",
            description = "Libro eliminado exitosamente",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "404",
            description = "Libro no encontrado",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))
        )
    })
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteBookById(
            @Parameter(description = "ID único del libro a eliminar (UUID)", required = true, example = "123e4567-e89b-12d3-a456-426614174000")
            @PathVariable UUID id) {
        deleteBookInteractor.deleteBookById(id);
        return ApiResponse.success("Libro eliminado exitosamente");
    }

    /**
     * Actualiza los datos de un libro existente.
     * 
     * @param id UUID del libro a actualizar
     * @param bookRequestDto DTO con los nuevos datos del libro
     * @return Respuesta con el libro actualizado
     */
    @Operation(
        summary = "Actualizar un libro",
        description = "Actualiza los datos de un libro existente. Valida que el ISBN no esté duplicado si se modifica."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "200",
            description = "Libro actualizado exitosamente",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "400",
            description = "Error de validación o ISBN duplicado",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "404",
            description = "Libro no encontrado",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))
        )
    })
    @PutMapping("/{id}")
    public ApiResponse<BookResponseDto> updateBook(
            @Parameter(description = "ID único del libro a actualizar (UUID)", required = true, example = "123e4567-e89b-12d3-a456-426614174000")
            @PathVariable UUID id,
            @Parameter(description = "Datos actualizados del libro", required = true)
            @RequestBody @Valid BookRequestDto bookRequestDto) {
        Book book = bookDtoMapper.toBook(bookRequestDto);
        BookResponseDto bookResponseDto = bookDtoMapper.toBookResponseDto(updateBookInteractor.updateBook(id, book));
        return ApiResponse.success(bookResponseDto, "Libro actualizado exitosamente");
    }
}
