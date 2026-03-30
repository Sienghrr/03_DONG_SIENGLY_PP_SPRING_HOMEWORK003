package com.kshrd.eventticketsystem.service.impl;

import com.kshrd.eventticketsystem.domain.Attendee;
import com.kshrd.eventticketsystem.dto.request.AttendeeRequest;
import com.kshrd.eventticketsystem.dto.response.PageResponse;
import com.kshrd.eventticketsystem.exception.ResourceNotFoundException;
import com.kshrd.eventticketsystem.properties.PaginationProperties;
import com.kshrd.eventticketsystem.repository.AttendeeRepository;
import com.kshrd.eventticketsystem.service.AttendeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {

    private final AttendeeRepository attendeeRepository;
    private final PaginationProperties paginationProperties;

    @Override
    public PageResponse<Attendee> getAllAttendees(Integer page, Integer size) {
        int actualSize = Math.min(size, paginationProperties.getMaxPageSize());
        List<Attendee> attendees = attendeeRepository.findAllAttendees(page, actualSize);
        long totalElements = attendeeRepository.countAllAttendees();
        return new PageResponse<>(attendees, totalElements, page, actualSize);
    }

    @Override
    public Attendee createAttendee(AttendeeRequest attendeeRequest) {
        return attendeeRepository.saveAttendee(attendeeRequest);
    }

    @Override
    public Attendee getAttendeeById(Long attendeeId) {
        return attendeeRepository.findAttendeeById(attendeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Attendee", attendeeId));
    }

    @Override
    public Attendee updateAttendeeById(Long attendeeId, AttendeeRequest attendeeRequest) {
        getAttendeeById(attendeeId);
        return attendeeRepository.updateAttendeeById(attendeeId, attendeeRequest);
    }

    @Override
    public void deleteAttendeeById(Long attendeeId) {
        getAttendeeById(attendeeId);
        attendeeRepository.deleteAttendeeById(attendeeId);
    }
}