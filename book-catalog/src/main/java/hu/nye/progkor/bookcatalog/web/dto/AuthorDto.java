package hu.nye.progkor.bookcatalog.web.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Data Transfer Object for Author.
 */
public class AuthorDto {

    private Long id;

    @NotBlank
    private String name;

    private String nationality;
    private Integer birthYear;

    public AuthorDto() {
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

    public String getNationality() {
        return nationality;
    }

    public void setNationality(final String nationality) {
        this.nationality = nationality;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(final Integer birthYear) {
        this.birthYear = birthYear;
    }
}
