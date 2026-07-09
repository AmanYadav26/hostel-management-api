package com.hostel.Management.Controller;

import com.hostel.Management.Entity.Booking;
import com.hostel.Management.Services.BookingServices;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingServices services;
    BookingController(BookingServices services){
        this.services=services;
    }

    @GetMapping
    public List<Booking> findAll(){
        return services.findAll();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Booking>> findByName(@RequestParam String name){
        List<Booking> n = services.findByName(name);
        if(n.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(n);
    }

    @PostMapping
    public ResponseEntity<Booking> addBooking(@Valid @RequestBody Booking b){
        Booking a = services.add(b);
        return ResponseEntity.status(201).body(a);
    }

}
