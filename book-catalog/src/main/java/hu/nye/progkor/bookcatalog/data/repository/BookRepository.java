package hu.nye.progkor.bookcatalog.data.repository;

import hu.nye.progkor.bookcatalog.data.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Book entities.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
