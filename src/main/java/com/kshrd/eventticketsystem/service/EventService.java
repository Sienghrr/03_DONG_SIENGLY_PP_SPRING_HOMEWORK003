package com.kshrd.eventticketsystem.service;

import com.kshrd.eventticketsystem.domain.Event;
import com.kshrd.eventticketsystem.dto.request.EventRequest;
import com.kshrd.eventticketsystem.dto.response.PageResponse;

public interface EventService {
    PageResponse<Event> getAllEvents(Integer page, Integer size);
    Event createEvent(EventRequest eventRequest);
    Event getEventById(Long eventId);
    Event updateEventById(Long eventId, EventRequest eventRequest);
    void deleteEventById(Long eventId);
}