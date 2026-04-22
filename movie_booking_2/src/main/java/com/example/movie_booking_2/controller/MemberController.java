package com.example.movie_booking_2.controller;

import com.example.movie_booking_2.entity.Member;
import com.example.movie_booking_2.service.MemberService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/member")
@Validated
public class MemberController {
    @Autowired
    MemberService mSer;

    @PostMapping("/add")
    public Member addMember(@Valid @RequestBody Member member){
        return mSer.saveMember(member);
    }

    @GetMapping("/all")
    public List<Member> getAll(){
        return mSer.showAll();
    }

    @GetMapping("/{id}")
    public Member search(@PathVariable int id){
        return mSer.find(id);
    }

    @PutMapping("/update/{id}/{city}")
    public Member update(@PathVariable int id,
                         @NotBlank(message = "City should not be empty or null") @PathVariable String city){
        return mSer.update(id, city);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        return mSer.delete(id);
    }

    @GetMapping("/bill/{id}")
    public String generateBill(@PathVariable int id){
        return mSer.generateBill(id);
    }
}
