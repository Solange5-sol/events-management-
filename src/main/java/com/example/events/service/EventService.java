package com.example.events.service;

import com.example.events.dto.EventCreateDTO;
import com.example.events.dto.EventResponseDTO;
import com.example.events.exception.CapacityExceededException;
import com.example.events.exception.EventNotFoundException;
import com.example.events.mapper.EventMapper;
import com.example.events.model.Event;
import com.example.events.repository.EventRepository;
import org.springframework.stereotype.Service;

@Service
public class EventService {
    private EventRepository eventRepository;
    private EventMapper eventMapper;
    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
        this.eventMapper = new EventMapper();
    }
    public EventResponseDTO createEvent(EventCreateDTO eventCreateDTO) {
        Event event=eventMapper.toEntity(eventCreateDTO);
        Event saveEvent=eventRepository.save(event);
        return eventMapper.toResponse(saveEvent);
    }
    public EventResponseDTO addAttendees(Long id) {
        try {
            Event event = eventRepository.findById(id)
                    .orElseThrow(() -> new EventNotFoundException("Event with id " + id + " not found"));

            if (event.getAttendeesCount() >= event.getCapacity()) {
                throw new CapacityExceededException("Event is full");
            }

            event.setAttendeesCount(event.getAttendeesCount() + 1);

            Event saved = eventRepository.save(event);

            return eventMapper.toResponse(saved);

        } catch (EventNotFoundException | CapacityExceededException e) {
            throw new RuntimeException();
        } catch (Exception ex) {
            throw new RuntimeException("Unexpected error occurred");
        }
    }
    public EventResponseDTO getEvent(Long id) {
        try{
            return eventRepository.findById(id).map(eventMapper::toResponse)
                    .orElseThrow(()->new EventNotFoundException("EVENT NOT FOUND"));
        }catch (EventNotFoundException e) {
            throw new RuntimeException();
        }
    }
}
