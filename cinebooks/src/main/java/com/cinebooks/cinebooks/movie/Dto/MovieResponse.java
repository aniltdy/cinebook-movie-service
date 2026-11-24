package com.cinebooks.cinebooks.movie.Dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieResponse {
    private Long id;
    private String title;
    private String description;
    private String language;
    private Integer duration;
    private String genre;
    private BigDecimal ticketPrice;
}
