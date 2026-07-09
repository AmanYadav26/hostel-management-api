package com.hostel.Management.Services;

import com.hostel.Management.Entity.Booking;
import com.hostel.Management.Entity.Room;
import com.hostel.Management.Repository.BookingRepository;
import com.hostel.Management.Repository.RoomRepository;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class BookingServices {

    private final BookingRepository repo;
    private final RoomRepository repo2;
    BookingServices(BookingRepository repo,RoomRepository repo2){
        this.repo=repo;
        this.repo2=repo2;
    }
    public List<Booking> findAll(){
        return repo.findAll();
    }
    public List<Booking> findByName(String name){
        return repo.findByCustomerName(name);
    }

    public Booking add(Booking b){
        Integer roomNumber = b.getRoomNumber();
        Room m = repo2.findByRoomNumber(roomNumber);
        if(m==null){
            throw  new RuntimeException("room not found");
        }
        if(!m.getIsAvailable()){
            throw new RuntimeException("room not avaialbe"+roomNumber);
        }
        m.setIsavailable(false);
        repo2.save(m);
        b.setBookingStatus("CONFIRMED");
        return repo.save(b);
    }
}
