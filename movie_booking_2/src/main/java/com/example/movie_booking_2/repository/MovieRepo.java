package com.example.movie_booking_2.repository;

import com.example.movie_booking_2.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepo extends JpaRepository<Movie, Integer> {
    Movie searchByLanguage(String language);
    Movie searchByGenre(String genre);
}
