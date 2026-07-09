package com.hostel.Management.Controller;

import com.hostel.Management.Entity.Room;
import com.hostel.Management.Services.RoomServices;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    private final RoomServices services;
    RoomController(RoomServices services){
        this.services=services;
    }

    @GetMapping
    public List<Room> findAll(){
        return services.findAll();
    }


    @PostMapping
    public ResponseEntity<Room> addRoom(@RequestBody Room r){
        Room a = services.addRoom(r);
        return ResponseEntity.status(201).body(a);
    }
    @GetMapping("/search")
    public ResponseEntity<List<Room>> availableRooms(@RequestParam String roomType){
        List<Room> e = services.availableRooms(roomType);
        if(e.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(e);
    }
}
