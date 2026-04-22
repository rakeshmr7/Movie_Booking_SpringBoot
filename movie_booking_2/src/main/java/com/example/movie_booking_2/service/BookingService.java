package com.example.movie_booking_2.service;

import com.example.movie_booking_2.entity.Booking;
import com.example.movie_booking_2.entity.Member;
import com.example.movie_booking_2.entity.Movie;
import com.example.movie_booking_2.repository.BookingRepo;
import com.example.movie_booking_2.repository.MemberRepo;
import com.example.movie_booking_2.repository.MovieRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {
    @Autowired
    BookingRepo bookingRepo;
    @Autowired
    MovieRepo movieRepo;

    @Autowired
    MemberRepo memberRepo;

    public Booking saveBooking(Booking booking) {
        booking.setBookingDate(Date.valueOf(LocalDate.now()));
        booking.setBookingStatus("Confirmed");
        Member member = memberRepo.findById(booking.getMember().getMemberId()).orElse(null);
        Movie movie = movieRepo.findById(booking.getMovie().getMovieId()).orElse(null);
        if(movie != null)
             booking.setTotalAmount(booking.getNoOfSeats() * movie.getTicketPrice());
        booking.setMovie(movie);
        booking.setMember(member);
        return bookingRepo.save(booking);
    }

    public List<Booking> showAll() {
        return bookingRepo.findAll();
    }

    public Booking getBooking(int id) {
        return bookingRepo.findById(id).orElse(null);
    }

    public Booking cancel(int id) {
        Booking booking = getBooking(id);
        if(booking == null) return null;
        booking.setBookingStatus("Cancelled");
        bookingRepo.save(booking);
        return booking;
    }
}
