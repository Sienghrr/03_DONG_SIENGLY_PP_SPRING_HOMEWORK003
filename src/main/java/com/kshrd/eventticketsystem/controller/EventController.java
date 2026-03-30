package com.kshrd.eventticketsystem.controller;

import com.kshrd.eventticketsystem.domain.Event;
import com.kshrd.eventticketsystem.dto.request.EventRequest;
import com.kshrd.eventticketsystem.dto.response.ApiResponse;
import com.kshrd.eventticketsystem.dto.response.PageResponse;
import com.kshrd.eventticketsystem.service.EventService;
import com.kshrd.eventticketsystem.utils.PaginationMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/events")
@RequiredArgsConstructor
@Validated
public class EventController {

    private final EventService eventService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Event>>> getAllEvents(
            @RequestParam(required = false, defaultValue = "1") @Min(1) Integer page,
            @RequestParam(required = false, defaultValue = "10") @Min(1) Integer size
    ) {
        PageResponse<Event> all = eventService.getAllEvents(page, size);

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.successWithPagination(
                        all.getContents(),
                        "Retrieved events successfully",
                        HttpStatus.OK.value(),
                        PaginationMapper.toPaginationDTO(all)
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Event>> createEvent(@Valid @RequestBody EventRequest eventRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        eventService.createEvent(eventRequest),
                        "Created event successfully",
                        HttpStatus.CREATED.value()
                )
        );
    }

    @GetMapping("{eventId}")
    public ResponseEntity<ApiResponse<Event>> getEventById(@PathVariable @Min(1) Long eventId) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(
                        eventService.getEventById(eventId),
                        "Retrieved event with id : %d successfully".formatted(eventId),
                        HttpStatus.OK.value()
                )
        );
    }

    @PutMapping("{eventId}")
    public ResponseEntity<ApiResponse<Event>> updateEventById(
            @PathVariable @Min(1) Long eventId,
            @Valid @RequestBody EventRequest eventRequest
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(
                        eventService.updateEventById(eventId, eventRequest),
                        "Updated event with id : %d successfully".formatted(eventId),
                        HttpStatus.OK.value()
                )
        );
    }

    @DeleteMapping("{eventId}")
    public ResponseEntity<ApiResponse<Void>> deleteEventById(@PathVariable @Min(1) Long eventId) {
        eventService.deleteEventById(eventId);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(
                        null,
                        "Deleted event with id : %d successfully".formatted(eventId),
                        HttpStatus.OK.value()
                )
        );
    }
}