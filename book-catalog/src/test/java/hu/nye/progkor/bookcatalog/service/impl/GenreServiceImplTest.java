package hu.nye.progkor.bookcatalog.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import hu.nye.progkor.bookcatalog.data.model.Genre;
import hu.nye.progkor.bookcatalog.data.repository.GenreRepository;
import hu.nye.progkor.bookcatalog.web.dto.GenreDto;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GenreServiceImplTest {

    @Mock
    private GenreRepository genreRepository;

    private GenreServiceImpl underTest;

    private Genre genre;

    @BeforeEach
    void setUp() {
        underTest = new GenreServiceImpl(genreRepository);
        genre = new Genre(1L, "Fantasy", "Magic and adventure");
    }

    @Test
    void findAllShouldReturnAllGenresAsDtos() {
        when(genreRepository.findAll()).thenReturn(List.of(genre));

        final List<GenreDto> result = underTest.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Fantasy");
    }

    @Test
    void findByIdShouldReturnDtoWhenFound() {
        when(genreRepository.findById(1L)).thenReturn(Optional.of(genre));

        final Optional<GenreDto> result = underTest.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getDescription()).isEqualTo("Magic and adventure");
    }

    @Test
    void findByIdShouldReturnEmptyWhenNotFound() {
        when(genreRepository.findById(99L)).thenReturn(Optional.empty());

        final Optional<GenreDto> result = underTest.findById(99L);

        assertThat(result).isEmpty();
    }

    @Test
    void createShouldSaveAndReturnDto() {
        final GenreDto dto = new GenreDto();
        dto.setName("Sci-Fi");
        dto.setDescription("Science and technology");

        when(genreRepository.save(any(Genre.class))).thenReturn(
            new Genre(2L, "Sci-Fi", "Science and technology"));

        final GenreDto result = underTest.create(dto);

        assertThat(result.getName()).isEqualTo("Sci-Fi");
        verify(genreRepository).save(any(Genre.class));
    }

    @Test
    void updateShouldModifyAndReturnDto() {
        final GenreDto dto = new GenreDto();
        dto.setName("Epic Fantasy");
        dto.setDescription("Updated description");

        when(genreRepository.findById(1L)).thenReturn(Optional.of(genre));
        when(genreRepository.save(any(Genre.class))).thenReturn(genre);

        final Optional<GenreDto> result = underTest.update(1L, dto);

        assertThat(result).isPresent();
        verify(genreRepository).save(genre);
    }

    @Test
    void updateShouldReturnEmptyWhenNotFound() {
        final GenreDto dto = new GenreDto();
        dto.setName("Unknown");

        when(genreRepository.findById(99L)).thenReturn(Optional.empty());

        final Optional<GenreDto> result = underTest.update(99L, dto);

        assertThat(result).isEmpty();
    }

    @Test
    void deleteByIdShouldCallRepository() {
        underTest.deleteById(1L);

        verify(genreRepository).deleteById(1L);
    }
}
