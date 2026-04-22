package com.example.movie_booking_2.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int movieId;
    @NotBlank(message = "Movie Name should be empty or null")
    private String movieName;
    @NotBlank(message = "Language should be empty or null")
    private String language;
    @NotBlank(message = "Genre should be empty or null")
    private String genre;
    @DecimalMin(value = "0.30", message = "Duration should be minimum 0.30 hours")
    private double duration;
    @Positive(message = "Price cannot be negative")
    private double ticketPrice;

    @OneToMany(mappedBy="movie")//refers to movie field in Booking
    @JsonIgnore
    private List<Booking> bookings;

    public Movie(String movieName, String language, String genre, double duration, double ticketPrice) {
        this.movieName = movieName;
        this.language = language;
        this.genre = genre;
        this.duration = duration;
        this.ticketPrice = ticketPrice;
    }
}
