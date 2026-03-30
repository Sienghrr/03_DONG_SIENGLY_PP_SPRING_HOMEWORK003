package com.kshrd.eventticketsystem.service;

import com.kshrd.eventticketsystem.domain.Attendee;
import com.kshrd.eventticketsystem.dto.request.AttendeeRequest;
import com.kshrd.eventticketsystem.dto.response.PageResponse;

public interface AttendeeService {
    PageResponse<Attendee> getAllAttendees(Integer page, Integer size);
    Attendee createAttendee(AttendeeRequest attendeeRequest);
    Attendee getAttendeeById(Long attendeeId);
    Attendee updateAttendeeById(Long attendeeId, AttendeeRequest attendeeRequest);
    void deleteAttendeeById(Long attendeeId);
}