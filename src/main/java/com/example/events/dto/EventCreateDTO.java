package com.example.events.dto;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class EventCreateDTO {
    @NotBlank(message = " title cannot be blank")
    private String title;

    @NotBlank(message = "Location can not be blank ")
    private String location;

    @Future(message = "Event date must be in the future")
    private LocalDate eventDate;

    @Min(value = 1, message = "capacity must be at least 1")
    private int capacity;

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
        return eventDate;
    }
    public void setDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }
    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
