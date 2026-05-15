package hu.nye.progkor.bookcatalog.service.impl;

import hu.nye.progkor.bookcatalog.data.model.Author;
import hu.nye.progkor.bookcatalog.data.repository.AuthorRepository;
import hu.nye.progkor.bookcatalog.service.AuthorService;
import hu.nye.progkor.bookcatalog.web.dto.AuthorDto;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of AuthorService.
 */
@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(final AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuthorDto> findAll() {
        return authorRepository.findAll()
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AuthorDto> findById(final Long id) {
        return authorRepository.findById(id).map(this::toDto);
    }

    @Override
    @Transactional
    public AuthorDto create(final AuthorDto authorDto) {
        final Author author = toEntity(authorDto);
        return toDto(authorRepository.save(author));
    }

    @Override
    @Transactional
    public Optional<AuthorDto> update(final Long id, final AuthorDto authorDto) {
        return authorRepository.findById(id).map(existing -> {
            existing.setName(authorDto.getName());
            existing.setNationality(authorDto.getNationality());
            existing.setBirthYear(authorDto.getBirthYear());
            return toDto(authorRepository.save(existing));
        });
    }

    @Override
    @Transactional
    public void deleteById(final Long id) {
        authorRepository.deleteById(id);
    }

    private AuthorDto toDto(final Author author) {
        final AuthorDto dto = new AuthorDto();
        dto.setId(author.getId());
        dto.setName(author.getName());
        dto.setNationality(author.getNationality());
        dto.setBirthYear(author.getBirthYear());
        return dto;
    }

    private Author toEntity(final AuthorDto dto) {
        return new Author(null, dto.getName(), dto.getNationality(), dto.getBirthYear());
    }
}
