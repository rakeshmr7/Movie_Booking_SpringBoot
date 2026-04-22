package com.example.movie_booking_2.service;

import com.example.movie_booking_2.entity.Booking;
import com.example.movie_booking_2.entity.Member;
import com.example.movie_booking_2.repository.MemberRepo;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {
    @Autowired
    MemberRepo memberRepo;
    public Member saveMember(Member member) {
        return memberRepo.save(member);
    }

    public List<Member> showAll() {
        return memberRepo.findAll();
    }

    public Member find(int id) {
        return memberRepo.findById(id).orElse(null);
    }

    public Member update(int id, String city) {
        Member member = find(id);
        if(member == null) return null;
        member.setCity(city);
        memberRepo.save(member);
        return member;
    }


    public String delete(int id) {
        Member member = find(id);
        if(member == null) return "Member not found";
        memberRepo.delete(member);
        return "Member id: " + member.getMemberId() + " deleted";
    }

    public String generateBill(int id) {
        Member member = find(id);
        if(member == null) return "Member not found";
        List<Booking> bookings = member.getBookings();
        StringBuilder sb = new StringBuilder();
        sb.append("Member name: " + member.getName()
                + "\nMember email: " + member.getEmail());
        for(Booking b : bookings){
            sb.append("\n\nMovie name: " + b.getMovie().getMovieName()
                    + "\nNumber of seats: " + b.getNoOfSeats()
                    + "\nPrice per head: " + b.getMovie().getTicketPrice()
                    + "\nTotal Price: " + b.getTotalAmount());
        }
        return sb.toString();
    }
}
