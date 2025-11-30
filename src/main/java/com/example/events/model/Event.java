package com.example.events.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="events")
public class Event {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String location;
    private LocalDate date;
    private int capacity;
    private int attendeesCount;

    public Event() {
    }
    public Event(Long id, String title, String location, LocalDate date, int capacity) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.date = date;
        this.capacity = capacity;
       this.attendeesCount = 0;
    }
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
