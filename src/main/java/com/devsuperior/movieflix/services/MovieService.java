package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository repository;

    @Transactional(readOnly = true)
    public Page<MovieDetailsDTO> findALlPaged(Pageable pageable, Long genreId) {

        Pageable sortedByTitle = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                Sort.by("title").ascending()
        );

        if (genreId != null) {
            Page<Movie> page = repository.findByGenreId(genreId, sortedByTitle);
            return page.map(MovieDetailsDTO::new);

        } else {
            Page<Movie> page = repository.findAll(sortedByTitle);

            return page.map(MovieDetailsDTO::new);
        }
    }

    @Transactional(readOnly = true)
    public MovieDetailsDTO findById(Long id) {

        Movie entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado")) ;

        return new MovieDetailsDTO(entity);
    }

}
