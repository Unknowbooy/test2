package hu.nye.progkor.bookcatalog;

import hu.nye.progkor.bookcatalog.data.model.Author;
import hu.nye.progkor.bookcatalog.data.model.Book;
import hu.nye.progkor.bookcatalog.data.model.Genre;
import hu.nye.progkor.bookcatalog.data.repository.AuthorRepository;
import hu.nye.progkor.bookcatalog.data.repository.BookRepository;
import hu.nye.progkor.bookcatalog.data.repository.GenreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with sample data on application start.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;
    private final BookRepository bookRepository;

    public DataInitializer(final AuthorRepository authorRepository,
                           final GenreRepository genreRepository,
                           final BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.genreRepository = genreRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(final String... args) {
        if (authorRepository.count() > 0) {
            return;
        }

        final Author tolkien = authorRepository.save(
            new Author(null, "J.R.R. Tolkien", "British", 1892));
        final Author orwell = authorRepository.save(
            new Author(null, "George Orwell", "British", 1903));
        final Author herbert = authorRepository.save(
            new Author(null, "Frank Herbert", "American", 1920));

        final Genre fantasy = genreRepository.save(
            new Genre(null, "Fantasy", "Fiction with magical and supernatural elements"));
        final Genre dystopia = genreRepository.save(
            new Genre(null, "Dystopia", "Fiction set in oppressive imagined societies"));
        final Genre scifi = genreRepository.save(
            new Genre(null, "Science Fiction", "Fiction based on scientific or technological themes"));

        bookRepository.save(new Book(null, "The Lord of the Rings", "978-0618640157",
            1954, 1178, "An epic high-fantasy novel.", tolkien, fantasy));
        bookRepository.save(new Book(null, "The Hobbit", "978-0547928227",
            1937, 310, "A fantasy novel and children's book.", tolkien, fantasy));
        bookRepository.save(new Book(null, "1984", "978-0451524935",
            1949, 328, "A dystopian social science fiction novel.", orwell, dystopia));
        bookRepository.save(new Book(null, "Animal Farm", "978-0451526342",
            1945, 112, "An allegorical novella.", orwell, dystopia));
        bookRepository.save(new Book(null, "Dune", "978-0441013593",
            1965, 412, "An epic science fiction novel.", herbert, scifi));
    }
}
