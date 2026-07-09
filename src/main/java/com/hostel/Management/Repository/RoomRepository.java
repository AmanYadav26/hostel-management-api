package com.hostel.Management.Repository;

import com.hostel.Management.Entity.Room;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room,Integer> {

    public List<Room> findByRoomTypeAndIsAvailableTrue(String roomType);
    public List<Room> findByIsAvailableTrue();

    public Room findByRoomNumber(Integer roomNumber);
}
