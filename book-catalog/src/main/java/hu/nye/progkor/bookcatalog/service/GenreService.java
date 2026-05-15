package hu.nye.progkor.bookcatalog.service;

import hu.nye.progkor.bookcatalog.web.dto.GenreDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Genre operations.
 */
public interface GenreService {

    List<GenreDto> findAll();

    Optional<GenreDto> findById(Long id);

    GenreDto create(GenreDto genreDto);

    Optional<GenreDto> update(Long id, GenreDto genreDto);

    void deleteById(Long id);
}
