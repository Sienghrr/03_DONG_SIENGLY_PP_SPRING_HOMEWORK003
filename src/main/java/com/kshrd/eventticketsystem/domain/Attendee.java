package com.kshrd.eventticketsystem.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Attendee {
    private Long attendeeId;
    private String attendeeName;
    private String email;
}