package com.kshrd.eventticketsystem.service.impl;

import com.kshrd.eventticketsystem.domain.Event;
import com.kshrd.eventticketsystem.dto.request.EventRequest;
import com.kshrd.eventticketsystem.dto.response.PageResponse;
import com.kshrd.eventticketsystem.exception.ResourceNotFoundException;
import com.kshrd.eventticketsystem.properties.PaginationProperties;
import com.kshrd.eventticketsystem.repository.EventAttendeeRepository;
import com.kshrd.eventticketsystem.repository.EventRepository;
import com.kshrd.eventticketsystem.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final EventAttendeeRepository eventAttendeeRepository;
    private final PaginationProperties paginationProperties;

    @Override
    public PageResponse<Event> getAllEvents(Integer page, Integer size) {
        int actualSize = Math.min(size, paginationProperties.getMaxPageSize());
        List<Event> events = eventRepository.findAllEvents(page, actualSize);
        long totalElements = eventRepository.countAllEvents();
        return new PageResponse<>(events, totalElements, page, actualSize);
    }

    @Override
    public Event createEvent(EventRequest eventRequest) {
        Event event = eventRepository.saveEvent(eventRequest);
        if (eventRequest.getAttendeeIds() != null && !eventRequest.getAttendeeIds().isEmpty()) {
            Set<Long> uniqueIds = new LinkedHashSet<>(eventRequest.getAttendeeIds());
            for (Long attendeeId : uniqueIds) {
                eventAttendeeRepository.insertEventAttendee(event.getEventId(), attendeeId);
            }
        }
        return getEventById(event.getEventId());
    }

    @Override
    public Event getEventById(Long eventId) {
        return eventRepository.findEventById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event", eventId));
    }

    @Override
    public Event updateEventById(Long eventId, EventRequest eventRequest) {
        getEventById(eventId);
        eventRepository.updateEventById(eventId, eventRequest);
        eventAttendeeRepository.deleteAllByEventId(eventId);
        if (eventRequest.getAttendeeIds() != null && !eventRequest.getAttendeeIds().isEmpty()) {
            Set<Long> uniqueIds = new LinkedHashSet<>(eventRequest.getAttendeeIds());

            for (Long attendeeId : uniqueIds) {
                eventAttendeeRepository.insertEventAttendee(eventId, attendeeId);
            }
        }
        return getEventById(eventId);
    }

    @Override
    public void deleteEventById(Long eventId) {
        getEventById(eventId);
        eventRepository.deleteEventById(eventId);
    }


}