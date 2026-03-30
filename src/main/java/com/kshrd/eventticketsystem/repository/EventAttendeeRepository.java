package com.kshrd.eventticketsystem.repository;

import com.kshrd.eventticketsystem.domain.Attendee;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EventAttendeeRepository {

    @Insert("""
            INSERT INTO events_attendees (event_id, attendee_id)
            VALUES (#{eventId}, #{attendeeId})
            """)
    int insertEventAttendee(@Param("eventId") Long eventId, @Param("attendeeId") Long attendeeId);

    @Delete("""
            DELETE FROM events_attendees
            WHERE event_id = #{eventId}
            """)
    int deleteAllByEventId(@Param("eventId") Long eventId);

    @Delete("""
            DELETE FROM events_attendees
            WHERE attendee_id = #{attendeeId}
            """)
    int deleteAllByAttendeeId(@Param("attendeeId") Long attendeeId);

    @Results(id = "eventAttendeeMap", value = {
            @Result(property = "attendeeId", column = "attendee_id"),
            @Result(property = "attendeeName", column = "attendee_name"),
            @Result(property = "email", column = "email")
    })
    @Select("""
            SELECT a.attendee_id, a.attendee_name, a.email
            FROM events_attendees ea
            INNER JOIN attendees a ON ea.attendee_id = a.attendee_id
            WHERE ea.event_id = #{eventId}
            ORDER BY a.attendee_id
            """)
    List<Attendee> findAttendeesByEventId(@Param("eventId") Long eventId);
}