package com.cinebooks.cinebooks.movie.Repository;

import com.cinebooks.cinebooks.movie.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie,Long> {

}
