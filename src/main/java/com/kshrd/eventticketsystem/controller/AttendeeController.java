package com.kshrd.eventticketsystem.controller;

import com.kshrd.eventticketsystem.domain.Attendee;
import com.kshrd.eventticketsystem.dto.request.AttendeeRequest;
import com.kshrd.eventticketsystem.dto.response.ApiResponse;
import com.kshrd.eventticketsystem.dto.response.PageResponse;
import com.kshrd.eventticketsystem.service.AttendeeService;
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
@RequestMapping("api/v1/attendees")
@RequiredArgsConstructor
@Validated
public class AttendeeController {

    private final AttendeeService attendeeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Attendee>>> getAllAttendees(
            @RequestParam(required = false, defaultValue = "1") @Min(1) Integer page,
            @RequestParam(required = false, defaultValue = "10") @Min(1) Integer size
    ) {
        PageResponse<Attendee> all = attendeeService.getAllAttendees(page, size);

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.successWithPagination(
                        all.getContents(),
                        "Retrieved attendees successfully",
                        HttpStatus.OK.value(),
                        PaginationMapper.toPaginationDTO(all)
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Attendee>> createAttendee(@Valid @RequestBody AttendeeRequest attendeeRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        attendeeService.createAttendee(attendeeRequest),
                        "Created attendee successfully",
                        HttpStatus.CREATED.value()
                )
        );
    }

    @GetMapping("{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>> getAttendeeById(@PathVariable @Min(1) Long attendeeId) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(
                        attendeeService.getAttendeeById(attendeeId),
                        "Retrieved attendee with id : %d successfully".formatted(attendeeId),
                        HttpStatus.OK.value()
                )
        );
    }

    @PutMapping("{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>> updateAttendeeById(
            @PathVariable @Min(1) Long attendeeId,
            @Valid @RequestBody AttendeeRequest attendeeRequest
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(
                        attendeeService.updateAttendeeById(attendeeId, attendeeRequest),
                        "Updated attendee with id : %d successfully".formatted(attendeeId),
                        HttpStatus.OK.value()
                )
        );
    }

    @DeleteMapping("{attendeeId}")
    public ResponseEntity<ApiResponse<Void>> deleteAttendeeById(@PathVariable @Min(1) Long attendeeId) {
        attendeeService.deleteAttendeeById(attendeeId);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(
                        null,
                        "Deleted attendee with id : %d successfully".formatted(attendeeId),
                        HttpStatus.OK.value()
                )
        );
    }
}