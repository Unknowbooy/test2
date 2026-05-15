package hu.nye.progkor.bookcatalog.service;

import hu.nye.progkor.bookcatalog.web.dto.BookDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Book operations.
 */
public interface BookService {

    /**
     * Returns all books.
     */
    List<BookDto> findAll();

    /**
     * Returns a book by its ID.
     */
    Optional<BookDto> findById(Long id);

    /**
     * Creates a new book.
     */
    BookDto create(BookDto bookDto);

    /**
     * Updates an existing book.
     */
    Optional<BookDto> update(Long id, BookDto bookDto);

    /**
     * Deletes a book by its ID.
     */
    void deleteById(Long id);
}
