package hu.nye.progkor.bookcatalog.web.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Data Transfer Object for Genre.
 */
public class GenreDto {

    private Long id;

    @NotBlank
    private String name;

    private String description;

    public GenreDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }
}
