package com.hostel.Management.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "BOOKING")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "customer name cannot be null")
    private String customerName;

    @NotNull(message = "room number cannot be empty")
    private Integer roomNumber;

    @NotNull
    @Min(1)
    private Integer nights;

    @NotBlank(message = "cannot be blank")
    String bookingStatus;

    public Booking(){

    }

    public Integer getId() {
        return id;
    }

    public Integer getNights() {
        return nights;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setNights(Integer nights) {
        this.nights = nights;
    }
}
