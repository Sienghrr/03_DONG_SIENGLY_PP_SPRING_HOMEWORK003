package com.kshrd.eventticketsystem.repository;

import com.kshrd.eventticketsystem.domain.Attendee;
import com.kshrd.eventticketsystem.dto.request.AttendeeRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

@Mapper
public interface AttendeeRepository {

    @Results(id = "attendeeMapper", value = {
            @Result(property = "attendeeId", column = "attendee_id"),
            @Result(property = "attendeeName", column = "attendee_name"),
    })
    @Select("""
            SELECT * FROM attendees
            ORDER BY attendee_id
            LIMIT #{size}
            OFFSET (#{page} - 1) * #{size}
            """)
    List<Attendee> findAllAttendees(@Param("page") Integer page, @Param("size") Integer size);

    @Select("""
            SELECT COUNT(*) FROM attendees
            """)
    long countAllAttendees();

    @ResultMap("attendeeMapper")
    @Select("""
            INSERT INTO attendees (attendee_name, email)
            VALUES (#{attendeeName}, #{email})
            RETURNING *
            """)
    Attendee saveAttendee(AttendeeRequest attendeeRequest);

    @ResultMap("attendeeMapper")
    @Select("""
            SELECT * FROM attendees
            WHERE attendee_id = #{attendeeId}
            """)
    Optional<Attendee> findAttendeeById(@Param("attendeeId") Long attendeeId);

    @ResultMap("attendeeMapper")
    @Select("""
            UPDATE attendees
            SET attendee_name = #{req.attendeeName},
                email = #{req.email}
            WHERE attendee_id = #{attendeeId}
            RETURNING *
            """)
    Attendee updateAttendeeById(@Param("attendeeId") Long attendeeId, @Param("req") AttendeeRequest attendeeRequest);

    @Delete("""
            DELETE FROM attendees
            WHERE attendee_id = #{attendeeId}
            """)
    int deleteAttendeeById(@Param("attendeeId") Long attendeeId);
}