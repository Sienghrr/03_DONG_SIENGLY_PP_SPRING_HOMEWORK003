package com.kshrd.eventticketsystem.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Venue {
    private Long venueId;
    private String venueName;
    private String location;
}
