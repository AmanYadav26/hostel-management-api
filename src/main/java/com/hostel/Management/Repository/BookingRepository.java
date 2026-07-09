package com.hostel.Management.Repository;

import com.hostel.Management.Entity.Booking;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Integer> {

    List<Booking> findByCustomerName(String customerName);
    List<Booking> findByBookingStatus(String bookingStatus);
}
