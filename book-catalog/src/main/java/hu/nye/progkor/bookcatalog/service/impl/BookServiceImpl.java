package hu.nye.progkor.bookcatalog.service.impl;

import hu.nye.progkor.bookcatalog.data.model.Author;
import hu.nye.progkor.bookcatalog.data.model.Book;
import hu.nye.progkor.bookcatalog.data.model.Genre;
import hu.nye.progkor.bookcatalog.data.repository.AuthorRepository;
import hu.nye.progkor.bookcatalog.data.repository.BookRepository;
import hu.nye.progkor.bookcatalog.data.repository.GenreRepository;
import hu.nye.progkor.bookcatalog.service.BookService;
import hu.nye.progkor.bookcatalog.web.dto.BookDto;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of BookService.
 */
@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;

    public BookServiceImpl(final BookRepository bookRepository,
                           final AuthorRepository authorRepository,
                           final GenreRepository genreRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.genreRepository = genreRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookDto> findAll() {
        return bookRepository.findAll()
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<BookDto> findById(final Long id) {
        return bookRepository.findById(id).map(this::toDto);
    }

    @Override
    @Transactional
    public BookDto create(final BookDto bookDto) {
        final Book book = toEntity(bookDto);
        final Book saved = bookRepository.save(book);
        return toDto(saved);
    }

    @Override
    @Transactional
    public Optional<BookDto> update(final Long id, final BookDto bookDto) {
        return bookRepository.findById(id).map(existing -> {
            existing.setTitle(bookDto.getTitle());
            existing.setIsbn(bookDto.getIsbn());
            existing.setPublishYear(bookDto.getPublishYear());
            existing.setPageCount(bookDto.getPageCount());
            existing.setDescription(bookDto.getDescription());
            final Author author = authorRepository.findById(bookDto.getAuthorId())
                .orElseThrow(() -> new IllegalArgumentException(
                    "Author not found: " + bookDto.getAuthorId()));
            existing.setAuthor(author);
            if (bookDto.getGenreId() != null) {
                final Genre genre = genreRepository.findById(bookDto.getGenreId())
                    .orElseThrow(() -> new IllegalArgumentException(
                        "Genre not found: " + bookDto.getGenreId()));
                existing.setGenre(genre);
            } else {
                existing.setGenre(null);
            }
            return toDto(bookRepository.save(existing));
        });
    }

    @Override
    @Transactional
    public void deleteById(final Long id) {
        bookRepository.deleteById(id);
    }

    private BookDto toDto(final Book book) {
        final BookDto dto = new BookDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setIsbn(book.getIsbn());
        dto.setPublishYear(book.getPublishYear());
        dto.setPageCount(book.getPageCount());
        dto.setDescription(book.getDescription());
        dto.setAuthorId(book.getAuthor().getId());
        dto.setAuthorName(book.getAuthor().getName());
        if (book.getGenre() != null) {
            dto.setGenreId(book.getGenre().getId());
            dto.setGenreName(book.getGenre().getName());
        }
        return dto;
    }

    private Book toEntity(final BookDto dto) {
        final Author author = authorRepository.findById(dto.getAuthorId())
            .orElseThrow(() -> new IllegalArgumentException(
                "Author not found: " + dto.getAuthorId()));
        Genre genre = null;
        if (dto.getGenreId() != null) {
            genre = genreRepository.findById(dto.getGenreId())
                .orElseThrow(() -> new IllegalArgumentException(
                    "Genre not found: " + dto.getGenreId()));
        }
        return new Book(null, dto.getTitle(), dto.getIsbn(),
            dto.getPublishYear(), dto.getPageCount(),
            dto.getDescription(), author, genre);
    }
}
