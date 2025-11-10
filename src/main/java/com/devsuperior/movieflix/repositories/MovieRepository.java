package com.devsuperior.movieflix.repositories;

import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.entities.Genre;
import com.devsuperior.movieflix.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query(
            nativeQuery = true,
            value = """
        SELECT m.*
        FROM tb_movie m
        INNER JOIN tb_genre g ON m.genre_id = g.id
        WHERE g.id = :genreId
        """
    )
    Page<Movie> findByGenreId(@Param("genreId") Long genreId, Pageable pageable);
}
