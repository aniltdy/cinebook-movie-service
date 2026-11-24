package com.cinebooks.cinebooks.movie.Dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Data
@Getter
@Setter
@RequiredArgsConstructor
public class MovieRequest {
    @NotBlank(message = "Movie title needed")
    @Size(max = 150, message = "Movie tile not exceed 150 characters")
    private String title;

    private String description;

    @NotBlank(message = "Language is needed")
    private String language;

    @NotNull
    @Positive
    private Integer duration;

    @NotBlank
    private String genre;

    @NotNull(message = "Ticket price is reuired")
    @DecimalMin(value = "1.00",message = "price greater than zero")
    private BigDecimal ticketPrice;
}
