package com.example.movie_booking_2.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId;
    private Date bookingDate;
    @Min(value = 1, message = "Provide at least 1 seats")
    private int noOfSeats;
    private double totalAmount;
    private String bookingStatus;

    @ManyToOne
    @JoinColumn(name = "memberId")
    private Member member;

    @ManyToOne
    @JoinColumn(name = "movieId")
    private Movie movie;

    //This constructor is never called
    public Booking(int noOfSeats,Member member, Movie movie) {
        this.noOfSeats = noOfSeats;
        this.member = member;
        this.movie = movie;
    }
}
