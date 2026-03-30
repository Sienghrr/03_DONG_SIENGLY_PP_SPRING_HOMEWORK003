package com.kshrd.eventticketsystem.service.impl;

import com.kshrd.eventticketsystem.domain.Venue;
import com.kshrd.eventticketsystem.dto.request.VenueRequest;
import com.kshrd.eventticketsystem.dto.response.PageResponse;
import com.kshrd.eventticketsystem.exception.ResourceNotFoundException;
import com.kshrd.eventticketsystem.properties.PaginationProperties;
import com.kshrd.eventticketsystem.repository.VenueRepository;
import com.kshrd.eventticketsystem.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {
    private final VenueRepository venueRepository;
    private final PaginationProperties paginationProperties;

    @Override
    public PageResponse<Venue> getAllVenues(Integer page, Integer size) {
        int actualSize = Math.min(size, paginationProperties.getMaxPageSize());
        List<Venue> venues = venueRepository.findAllVenues(page,actualSize);
        long totalElements = venueRepository.countAllVenues();
        return new PageResponse<>(venues, totalElements, page, actualSize);
    }

    @Override
    public Venue createVenue(VenueRequest venueRequest) {
        return venueRepository.saveVenue(venueRequest);
    }

    @Override
    public Venue getVenueById(Long venueId) {
        return venueRepository
                .findVenueByVenueId(venueId)
                .orElseThrow(() -> new ResourceNotFoundException("Venue", venueId));

    }

    @Override
    public Venue updateVenueById(Long venueId, VenueRequest venueRequest) {
        getVenueById(venueId);
        return venueRepository.updateVenueByVenueId(venueId, venueRequest);
    }

    @Override
    public void deleteVenueById(Long venueId) {
        getVenueById(venueId);
        venueRepository.deleteVenueByVenueId(venueId);
    }
}
