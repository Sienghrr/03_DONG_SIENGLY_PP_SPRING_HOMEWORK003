package com.kshrd.eventticketsystem.service;

import com.kshrd.eventticketsystem.domain.Venue;
import com.kshrd.eventticketsystem.dto.request.VenueRequest;
import com.kshrd.eventticketsystem.dto.response.PageResponse;

public interface VenueService {
    PageResponse<Venue> getAllVenues(Integer page, Integer size);

    Venue createVenue(VenueRequest venueRequest);

    Venue getVenueById(Long venueId);

    Venue updateVenueById(Long venueId, VenueRequest venueRequest);

    void deleteVenueById(Long venueId);
}
