package com.example.movie_booking_2.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int memberId;
    @NotBlank(message = "Name should be empty or null")
    @Size(min = 3, max = 20, message = "Name should have at least 3 and at most 20 characters")
    private String name;
    @Email(message = "Enter valid email")
    private String email;
    @Size(min = 10, max = 10, message = "Mobile number should have exactly 10 characters")
    private String mobileNo;
    @NotBlank(message = "City should not be empty or null")
    private String city;
    @NotBlank(message = "Password should be empty")
    @Size(min = 6, message = "Password should have minimum 6 characters")
    private String password;

    @OneToMany(mappedBy = "member") //refers to the member field in Booking
    @JsonIgnore
    private List<Booking> bookings;

    public Member(String name, String email, String mobileNo, String city, String password) {
        this.name = name;
        this.email = email;
        this.mobileNo = mobileNo;
        this.city = city;
        this.password = password;
    }
}
