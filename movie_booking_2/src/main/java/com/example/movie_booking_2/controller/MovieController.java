package com.example.movie_booking_2.controller;

import com.example.movie_booking_2.entity.Movie;
import com.example.movie_booking_2.service.MovieService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
@Validated
public class MovieController {
    @Autowired
    MovieService mSer;

    @PostMapping("/add")
    public Movie addMovie(@Valid @RequestBody Movie movie){
        return mSer.saveMovie(movie);
    }

    @GetMapping("/all")
    public List<Movie> getAll(){
        return mSer.showAll();
    }

    @GetMapping("/{id}")
    public Movie search(@PathVariable int id){
        return mSer.getMovie(id);
    }

    @PutMapping("/update/{id}/{price}")
    public Movie update(@PathVariable int id,
                        @PathVariable @Positive(message = "Price cannot be negative") double price){
        return mSer.update(id, price);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        return mSer.delete(id);
    }

    @GetMapping("/language/{lang}")
    public Movie searchByLan(@PathVariable String lan){
        return mSer.searchByLan(lan);
    }

    @GetMapping("/genre/{genre}")
    public Movie searchByGenre(@PathVariable String genre){
        return mSer.searchByGenre(genre);
    }
}
