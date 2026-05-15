package hu.nye.progkor.bookcatalog.data.repository;

import hu.nye.progkor.bookcatalog.data.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Genre entities.
 */
@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {
}
