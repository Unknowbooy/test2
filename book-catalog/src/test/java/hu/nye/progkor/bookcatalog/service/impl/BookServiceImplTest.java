package hu.nye.progkor.bookcatalog.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import hu.nye.progkor.bookcatalog.data.model.Author;
import hu.nye.progkor.bookcatalog.data.model.Book;
import hu.nye.progkor.bookcatalog.data.model.Genre;
import hu.nye.progkor.bookcatalog.data.repository.AuthorRepository;
import hu.nye.progkor.bookcatalog.data.repository.BookRepository;
import hu.nye.progkor.bookcatalog.data.repository.GenreRepository;
import hu.nye.progkor.bookcatalog.web.dto.BookDto;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BookServiceImplTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private GenreRepository genreRepository;

    private BookServiceImpl underTest;

    private Author author;
    private Genre genre;
    private Book book;

    @BeforeEach
    void setUp() {
        underTest = new BookServiceImpl(bookRepository, authorRepository, genreRepository);
        author = new Author(1L, "George Orwell", "British", 1903);
        genre = new Genre(1L, "Dystopia", "Dark futures");
        book = new Book(1L, "1984", "978-0451524935", 1949, 328, "A dystopian novel.", author, genre);
    }

    @Test
    void findAllShouldReturnAllBooksAsDtos() {
        when(bookRepository.findAll()).thenReturn(List.of(book));

        final List<BookDto> result = underTest.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("1984");
        assertThat(result.get(0).getAuthorName()).isEqualTo("George Orwell");
        assertThat(result.get(0).getGenreName()).isEqualTo("Dystopia");
    }

    @Test
    void findByIdShouldReturnDtoWhenBookExists() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        final Optional<BookDto> result = underTest.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("1984");
        assertThat(result.get().getAuthorId()).isEqualTo(1L);
    }

    @Test
    void findByIdShouldReturnEmptyWhenBookNotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        final Optional<BookDto> result = underTest.findById(99L);

        assertThat(result).isEmpty();
    }

    @Test
    void createShouldPersistAndReturnDto() {
        final BookDto dto = new BookDto();
        dto.setTitle("Animal Farm");
        dto.setAuthorId(1L);
        dto.setGenreId(1L);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(genreRepository.findById(1L)).thenReturn(Optional.of(genre));
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        final BookDto result = underTest.create(dto);

        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("1984");
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    void createShouldThrowWhenAuthorNotFound() {
        final BookDto dto = new BookDto();
        dto.setTitle("Unknown");
        dto.setAuthorId(99L);

        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> underTest.create(dto))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Author not found");
    }

    @Test
    void createShouldWorkWithoutGenre() {
        final BookDto dto = new BookDto();
        dto.setTitle("1984");
        dto.setAuthorId(1L);
        dto.setGenreId(null);

        final Book bookNoGenre = new Book(1L, "1984", null, 1949, 328, null, author, null);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenReturn(bookNoGenre);

        final BookDto result = underTest.create(dto);

        assertThat(result).isNotNull();
        assertThat(result.getGenreId()).isNull();
    }

    @Test
    void updateShouldModifyAndReturnDto() {
        final BookDto dto = new BookDto();
        dto.setTitle("1984 Updated");
        dto.setAuthorId(1L);
        dto.setGenreId(1L);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(genreRepository.findById(1L)).thenReturn(Optional.of(genre));
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        final Optional<BookDto> result = underTest.update(1L, dto);

        assertThat(result).isPresent();
        verify(bookRepository).save(book);
    }

    @Test
    void updateShouldReturnEmptyWhenBookNotFound() {
        final BookDto dto = new BookDto();
        dto.setTitle("Not Found");
        dto.setAuthorId(1L);

        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        final Optional<BookDto> result = underTest.update(99L, dto);

        assertThat(result).isEmpty();
    }

    @Test
    void updateShouldClearGenreWhenGenreIdIsNull() {
        final BookDto dto = new BookDto();
        dto.setTitle("1984");
        dto.setAuthorId(1L);
        dto.setGenreId(null);

        final Book savedBook = new Book(1L, "1984", null, 1949, 328, null, author, null);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenReturn(savedBook);

        final Optional<BookDto> result = underTest.update(1L, dto);

        assertThat(result).isPresent();
        assertThat(result.get().getGenreId()).isNull();
    }

    @Test
    void deleteByIdShouldCallRepository() {
        underTest.deleteById(1L);

        verify(bookRepository).deleteById(1L);
    }
}
