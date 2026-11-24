package com.cinebooks.cinebooks.movie.Controller;

import com.cinebooks.cinebooks.movie.Dto.MovieRequest;
import com.cinebooks.cinebooks.movie.Dto.MovieResponse;
import com.cinebooks.cinebooks.movie.Entity.Movie;
import com.cinebooks.cinebooks.movie.Service.MovieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/movies")
public class MovieController {
    private final MovieService movieService;

    @PostMapping
    public MovieResponse addMovie(@Valid @RequestBody MovieRequest movie) {
        return movieService.addMovie(movie);
    }

    @GetMapping("/allMovie")
    public Page<MovieResponse> getAllMovies(@RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "5") int size,
                                            @RequestParam(defaultValue = "id") String sortBy,
                                            @RequestParam(defaultValue = "asc") String direction) {
        return movieService.getAllMovies(page, size, sortBy, direction);
    }

    @PutMapping("/{id}")
    public MovieResponse updateMovie(@PathVariable Long id, @Valid @RequestBody MovieRequest movieRequest) {
        return movieService.UpdateMovie(id, movieRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
    }

    @GetMapping("/{id}")
    public MovieResponse getMovieById(@PathVariable Long id) {
        return movieService.findMovieById(id);
    }
}
