package com.example.events.mapper;

import com.example.events.dto.EventCreateDTO;
import com.example.events.dto.EventResponseDTO;
import com.example.events.model.Event;

public class EventMapper {

    public Event toEntity(EventCreateDTO eventCreateDTO) {
        Event event = new Event();
        event.setTitle(eventCreateDTO.getTitle());
        event.setLocation(eventCreateDTO.getLocation());
        event.setDate(eventCreateDTO.getDate());
        event.setCapacity(eventCreateDTO.getCapacity());
        return event;
    }
    public EventResponseDTO toResponse(Event event) {
        EventResponseDTO e = new EventResponseDTO();
        e.setId(event.getId());
        e.setTitle(event.getTitle());
        e.setLocation(event.getLocation());
        e.setDate(event.getDate());
        e.setCapacity(event.getCapacity());
        e.setAttendeesCount(event.getAttendeesCount());
        return e;
    }
}
