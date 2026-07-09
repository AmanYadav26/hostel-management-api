package com.hostel.Management.Services;


import com.hostel.Management.Entity.Room;
import com.hostel.Management.Repository.RoomRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomServices {
    private final RoomRepository repo;
    RoomServices(RoomRepository repo){
        this.repo=repo;
    }

    public List<Room> findAll(){
        return repo.findAll();
    }


    public Room addRoom(Room r){
        return repo.save(r);
    }
    public List<Room> availableRooms(String roomType){
        return repo.findByRoomTypeAndIsAvailableTrue(roomType);
    }

}
