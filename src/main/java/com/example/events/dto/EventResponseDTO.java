package com.example.events.dto;

import java.time.LocalDate;

public class EventResponseDTO {

    private Long id;
    private String title;
    private String location;
    private LocalDate date;
    private int capacity;
    private int attendeesCount=0;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    public int getAttendeesCount() {
        return attendeesCount;
    }
    public void setAttendeesCount(int attendeesCount) {
        this.attendeesCount = attendeesCount;
    }
}
