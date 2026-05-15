package hu.nye.progkor.bookcatalog.data.repository;

import hu.nye.progkor.bookcatalog.data.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Author entities.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
}
