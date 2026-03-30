package com.kshrd.eventticketsystem.repository;

import com.kshrd.eventticketsystem.domain.Event;
import com.kshrd.eventticketsystem.dto.request.EventRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

@Mapper
public interface EventRepository {

    @Results(id = "eventMapper", value = {
            @Result(property = "eventId", column = "event_id"),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venue", column = "venue_id",
                    one = @One(select = "com.kshrd.eventticketsystem.repository.VenueRepository.findVenueByVenueId")),
            @Result(property = "attendees", column = "event_id",
                    many = @Many(select = "com.kshrd.eventticketsystem.repository.EventAttendeeRepository.findAttendeesByEventId"))
    })
    @Select("""
            SELECT * FROM events
            ORDER BY event_id
            LIMIT #{size}
            OFFSET (#{page} - 1) * #{size}
            """)
    List<Event> findAllEvents(@Param("page") Integer page, @Param("size") Integer size);

    @Select("""
            SELECT COUNT(*) FROM events
            """)
    long countAllEvents();

    @ResultMap("eventMapper")
    @Select("""
            SELECT * FROM events
            WHERE event_id = #{eventId}
            """)
    Optional<Event> findEventById(@Param("eventId") Long eventId);

    @Select("""
            INSERT INTO events (event_name, event_date, venue_id)
            VALUES (#{eventName}, #{eventDate}, #{venueId})
            RETURNING *
            """)
    @ResultMap("eventMapper")
    Event saveEvent(EventRequest eventRequest);

    @Select("""
            UPDATE events
            SET event_name = #{req.eventName},
                event_date = #{req.eventDate},
                venue_id = #{req.venueId}
            WHERE event_id = #{eventId}
            RETURNING *
            """)
    @ResultMap("eventMapper")
    Event updateEventById(@Param("eventId") Long eventId, @Param("req") EventRequest eventRequest);

    @Delete("""
            DELETE FROM events
            WHERE event_id = #{eventId}
            """)
    int deleteEventById(@Param("eventId") Long eventId);
}