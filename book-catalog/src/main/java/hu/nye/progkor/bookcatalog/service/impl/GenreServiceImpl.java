package hu.nye.progkor.bookcatalog.service.impl;

import hu.nye.progkor.bookcatalog.data.model.Genre;
import hu.nye.progkor.bookcatalog.data.repository.GenreRepository;
import hu.nye.progkor.bookcatalog.service.GenreService;
import hu.nye.progkor.bookcatalog.web.dto.GenreDto;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of GenreService.
 */
@Service
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;

    public GenreServiceImpl(final GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<GenreDto> findAll() {
        return genreRepository.findAll()
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GenreDto> findById(final Long id) {
        return genreRepository.findById(id).map(this::toDto);
    }

    @Override
    @Transactional
    public GenreDto create(final GenreDto genreDto) {
        final Genre genre = toEntity(genreDto);
        return toDto(genreRepository.save(genre));
    }

    @Override
    @Transactional
    public Optional<GenreDto> update(final Long id, final GenreDto genreDto) {
        return genreRepository.findById(id).map(existing -> {
            existing.setName(genreDto.getName());
            existing.setDescription(genreDto.getDescription());
            return toDto(genreRepository.save(existing));
        });
    }

    @Override
    @Transactional
    public void deleteById(final Long id) {
        genreRepository.deleteById(id);
    }

    private GenreDto toDto(final Genre genre) {
        final GenreDto dto = new GenreDto();
        dto.setId(genre.getId());
        dto.setName(genre.getName());
        dto.setDescription(genre.getDescription());
        return dto;
    }

    private Genre toEntity(final GenreDto dto) {
        return new Genre(null, dto.getName(), dto.getDescription());
    }
}
