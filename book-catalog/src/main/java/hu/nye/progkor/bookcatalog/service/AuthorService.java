package hu.nye.progkor.bookcatalog.service;

import hu.nye.progkor.bookcatalog.web.dto.AuthorDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Author operations.
 */
public interface AuthorService {

    List<AuthorDto> findAll();

    Optional<AuthorDto> findById(Long id);

    AuthorDto create(AuthorDto authorDto);

    Optional<AuthorDto> update(Long id, AuthorDto authorDto);

    void deleteById(Long id);
}
