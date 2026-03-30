package com.kshrd.eventticketsystem.controller;

import com.kshrd.eventticketsystem.domain.Venue;
import com.kshrd.eventticketsystem.dto.request.VenueRequest;
import com.kshrd.eventticketsystem.dto.response.ApiResponse;
import com.kshrd.eventticketsystem.dto.response.PageResponse;
import com.kshrd.eventticketsystem.service.VenueService;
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
@RequestMapping("api/v1/venues")
@RequiredArgsConstructor
@Validated
public class VenueController {

    private final VenueService venueService;


    @GetMapping
    public ResponseEntity<ApiResponse<List<Venue>>> getAllVenues(
            @RequestParam(required = false, defaultValue = "1") @Min(1) Integer page,
            @RequestParam(required = false, defaultValue = "10") @Min(1) Integer size
    ) {
        PageResponse<Venue> all = venueService.getAllVenues(page, size);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.successWithPagination(
                        all.getContents(),
                        "Retrieved venues successfully",
                        HttpStatus.OK.value(),
                        PaginationMapper.toPaginationDTO(all)
                ));

    }

    @PostMapping
    public ResponseEntity<ApiResponse<Venue>> createVenue(@Valid @RequestBody VenueRequest venueRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        venueService.createVenue(venueRequest),
                        "Created venue successfully",
                        HttpStatus.CREATED.value()
                )
        );
    }

    @GetMapping("{venueId}")
    public ResponseEntity<ApiResponse<Venue>> getVenueByVenueId(@PathVariable @Min(1) Long venueId) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(
                        venueService.getVenueById(venueId),
                        "Retrieved venue with id : %d successfully".formatted(venueId),
                        HttpStatus.OK.value()
                )
        );
    }

    @PutMapping("{venueId}")
    public ResponseEntity<ApiResponse<Venue>> updateVenueByVenueId(@PathVariable @Min(1) Long venueId, @Valid @RequestBody VenueRequest venueRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(
                        venueService.updateVenueById(venueId, venueRequest),
                        "Updated venue with id : %d successfully".formatted(venueId),
                        HttpStatus.OK.value()
                )
        );
    }

    @DeleteMapping("{venueId}")
    public ResponseEntity<ApiResponse<Void>> deleteVenueByVenueId(@PathVariable @Min(1) Long venueId) {
        venueService.deleteVenueById(venueId);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(
                        null,
                        "Deleted venue with id : %d successfully".formatted(venueId),
                        HttpStatus.OK.value()
                )
        );
    }

}
