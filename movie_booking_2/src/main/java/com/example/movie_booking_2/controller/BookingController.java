package com.example.movie_booking_2.controller;

import com.example.movie_booking_2.entity.Booking;
import com.example.movie_booking_2.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
@Validated
public class BookingController {
    @Autowired
    BookingService bSer;

    @PostMapping("/add")
    public Booking addBooking(@Valid @RequestBody Booking booking){
        return bSer.saveBooking(booking);
    }

    @GetMapping("/all")
    public List<Booking> getAll(){
        return bSer.showAll();
    }

    @GetMapping("/{id}")
    public Booking search(@PathVariable int id){
        return bSer.getBooking(id);
    }

    @PutMapping("/cancel/{id}")
    public Booking cancel(@PathVariable int id){
        return bSer.cancel(id);
    }
}
