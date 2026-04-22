package com.example.movie_booking_2.service;

import com.example.movie_booking_2.entity.Movie;
import com.example.movie_booking_2.repository.MovieRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    MovieRepo movieRepo;
    public Movie saveMovie(@Valid Movie movie) {
        return movieRepo.save(movie);
    }

    public List<Movie> showAll() {
        return movieRepo.findAll();
    }

    public Movie getMovie(int id) {
        return movieRepo.findById(id).orElse(null);
    }


    public Movie update(int id, double price) {
        Movie movie = getMovie(id);
        if(movie == null) return null;
        movie.setTicketPrice(price);
        movieRepo.save(movie);
        return movie;
    }

    public String delete(int id) {
        Movie movie = getMovie(id);
        if(movie == null) return "movie not found";
        movieRepo.delete(movie);
        return "movie deleted";
    }

    public Movie searchByLan(String language){
        return movieRepo.searchByLanguage(language);
    }

    public Movie searchByGenre(String genre) {
        return movieRepo.searchByGenre(genre);
    }
}
