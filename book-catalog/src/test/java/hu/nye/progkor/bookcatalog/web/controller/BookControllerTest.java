package hu.nye.progkor.bookcatalog.web.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import hu.nye.progkor.bookcatalog.service.BookService;
import hu.nye.progkor.bookcatalog.web.dto.BookDto;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    private BookDto bookDto;

    @BeforeEach
    void setUp() {
        bookDto = new BookDto();
        bookDto.setId(1L);
        bookDto.setTitle("1984");
        bookDto.setAuthorId(1L);
        bookDto.setAuthorName("George Orwell");
        bookDto.setGenreId(1L);
        bookDto.setGenreName("Dystopia");
    }

    @Test
    void findAllShouldReturn200WithList() throws Exception {
        when(bookService.findAll()).thenReturn(List.of(bookDto));

        mockMvc.perform(get("/api/books"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].title").value("1984"))
            .andExpect(jsonPath("$[0].authorName").value("George Orwell"));
    }

    @Test
    void findByIdShouldReturn200WhenFound() throws Exception {
        when(bookService.findById(1L)).thenReturn(Optional.of(bookDto));

        mockMvc.perform(get("/api/books/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title").value("1984"));
    }

    @Test
    void findByIdShouldReturn404WhenNotFound() throws Exception {
        when(bookService.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/books/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    void createShouldReturn201WithCreatedBook() throws Exception {
        final BookDto request = new BookDto();
        request.setTitle("Animal Farm");
        request.setAuthorId(1L);

        when(bookService.create(any(BookDto.class))).thenReturn(bookDto);

        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title").value("1984"));
    }

    @Test
    void createShouldReturn400WhenTitleIsBlank() throws Exception {
        final BookDto request = new BookDto();
        request.setTitle("");
        request.setAuthorId(1L);

        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest());
    }

    @Test
    void updateShouldReturn200WhenBookExists() throws Exception {
        when(bookService.update(eq(1L), any(BookDto.class))).thenReturn(Optional.of(bookDto));

        mockMvc.perform(put("/api/books/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(bookDto)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title").value("1984"));
    }

    @Test
    void updateShouldReturn404WhenNotFound() throws Exception {
        when(bookService.update(eq(99L), any(BookDto.class))).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/books/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(bookDto)))
            .andExpect(status().isNotFound());
    }

    @Test
    void deleteShouldReturn204() throws Exception {
        mockMvc.perform(delete("/api/books/1"))
            .andExpect(status().isNoContent());
    }
}
