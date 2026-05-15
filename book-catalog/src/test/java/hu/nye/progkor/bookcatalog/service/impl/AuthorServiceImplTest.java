package hu.nye.progkor.bookcatalog.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import hu.nye.progkor.bookcatalog.data.model.Author;
import hu.nye.progkor.bookcatalog.data.repository.AuthorRepository;
import hu.nye.progkor.bookcatalog.web.dto.AuthorDto;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AuthorServiceImplTest {

    @Mock
    private AuthorRepository authorRepository;

    private AuthorServiceImpl underTest;

    private Author author;

    @BeforeEach
    void setUp() {
        underTest = new AuthorServiceImpl(authorRepository);
        author = new Author(1L, "George Orwell", "British", 1903);
    }

    @Test
    void findAllShouldReturnAllAuthorsAsDtos() {
        when(authorRepository.findAll()).thenReturn(List.of(author));

        final List<AuthorDto> result = underTest.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("George Orwell");
        assertThat(result.get(0).getNationality()).isEqualTo("British");
        assertThat(result.get(0).getBirthYear()).isEqualTo(1903);
    }

    @Test
    void findByIdShouldReturnDtoWhenFound() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        final Optional<AuthorDto> result = underTest.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(1L);
    }

    @Test
    void findByIdShouldReturnEmptyWhenNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        final Optional<AuthorDto> result = underTest.findById(99L);

        assertThat(result).isEmpty();
    }

    @Test
    void createShouldSaveAndReturnDto() {
        final AuthorDto dto = new AuthorDto();
        dto.setName("Frank Herbert");
        dto.setNationality("American");
        dto.setBirthYear(1920);

        when(authorRepository.save(any(Author.class))).thenReturn(
            new Author(2L, "Frank Herbert", "American", 1920));

        final AuthorDto result = underTest.create(dto);

        assertThat(result.getName()).isEqualTo("Frank Herbert");
        verify(authorRepository).save(any(Author.class));
    }

    @Test
    void updateShouldModifyAndReturnDto() {
        final AuthorDto dto = new AuthorDto();
        dto.setName("Eric Blair");
        dto.setNationality("British");
        dto.setBirthYear(1903);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.save(any(Author.class))).thenReturn(author);

        final Optional<AuthorDto> result = underTest.update(1L, dto);

        assertThat(result).isPresent();
        verify(authorRepository).save(author);
    }

    @Test
    void updateShouldReturnEmptyWhenNotFound() {
        final AuthorDto dto = new AuthorDto();
        dto.setName("Nobody");

        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        final Optional<AuthorDto> result = underTest.update(99L, dto);

        assertThat(result).isEmpty();
    }

    @Test
    void deleteByIdShouldCallRepository() {
        underTest.deleteById(1L);

        verify(authorRepository).deleteById(1L);
    }
}
