package com.hostel.Management.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="ROOM")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="ROOMNUMBER")
    @NotNull(message = "roomnumber cannot be empty")
    private Integer roomNumber;

    @Column(name="ROOMTYPE")
    @NotBlank(message = "roomtype cannot be blank")
    private String roomType;

    @Column(name="PRICEPERNIGHT")
    @NotNull(message = "price can not be null")
    @Min(value = 500,message = "can not be less than 500")
    private Integer pricePerNight;

    @Column(name = "ISAVAILABLE")
    private Boolean isAvailable;

    public Room(){

    }

    public Integer getId() {
        return id;
    }

    public Integer getPricePerNight() {
        return pricePerNight;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setIsavailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public void setPricePerNight(Integer pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
}
