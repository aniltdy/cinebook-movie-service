package com.cinebooks.cinebooks.movie.Service;

import com.cinebooks.cinebooks.movie.Dto.MovieRequest;
import com.cinebooks.cinebooks.movie.Dto.MovieResponse;
import com.cinebooks.cinebooks.movie.Entity.Movie;
import com.cinebooks.cinebooks.movie.Repository.MovieRepository;
import lombok.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@Service
@Setter
@Getter
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    private static final Set<String> Allowed_Fields = Set.of("id", "title", "duration", "language", "genre","ticketPrice");

    /**
     * Add the Movie by Request
     *
     * @param movieRequest to get the user request
     */
    public MovieResponse addMovie(MovieRequest movieRequest) {
        Movie movie = new Movie();
        movie.setTitle(movieRequest.getTitle());
        movie.setDescription(movieRequest.getDescription());
        movie.setLanguage(movieRequest.getLanguage());
        movie.setDuration(movieRequest.getDuration());
        movie.setGenre(movieRequest.getGenre());
        movie.setTicketPrice(movieRequest.getTicketPrice());
        Movie savedMovie = movieRepository.save(movie);
        return convertToResponse(savedMovie);
    }

    /* Get All the Movie by Pagination*/
    public Page<MovieResponse> getAllMovies(int page, int size, String sortBy, String direction) {
        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Page number can't be negative or Page size be between 1 and 100");
        }
        if (!Allowed_Fields.contains(sortBy)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid sort field:" + sortBy);
        }
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        Page<Movie> moviePage = movieRepository.findAll(pageable);
        return moviePage.map(this::convertToResponse);
    }

    /**
     * Update the Movie by Id and Request
     *
     * @param id           id to get the movie for updation
     * @param movieRequest to get the user request
     */
    public MovieResponse UpdateMovie(Long id, MovieRequest movieRequest) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "movie not found with id" + id));
        movie.setTitle(movieRequest.getTitle());
        movie.setDescription(movieRequest.getDescription());
        movie.setLanguage(movieRequest.getLanguage());
        movie.setDuration(movieRequest.getDuration());
        movie.setGenre(movieRequest.getGenre());
        movie.setTicketPrice(movieRequest.getTicketPrice());
        Movie updatedMovie = movieRepository.save(movie);
        return convertToResponse(updatedMovie);
    }

    /**
     * Delete the Movie by Id
     *
     * @param id id to delete the movie
     */
    public void deleteMovie(Long id) {
        Movie movie = getMovieRepository().findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "movie not found with id" + id));
        ;
        movieRepository.delete(movie);
    }

    /**
     * Find the Movie by Id
     *
     * @param id id to get the movie for particular Movie
     */
    public MovieResponse findMovieById(Long id) {
        Movie movie = movieRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found with id" + id));
        return convertToResponse(movie);
    }

    private MovieResponse convertToResponse(Movie movie) {
        return new MovieResponse(movie.getId(), movie.getTitle(), movie.getDescription(), movie.getLanguage(), movie.getDuration(), movie.getGenre(),movie.getTicketPrice());
    }
}
