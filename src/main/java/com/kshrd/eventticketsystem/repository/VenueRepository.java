package com.kshrd.eventticketsystem.repository;


import com.kshrd.eventticketsystem.domain.Venue;
import com.kshrd.eventticketsystem.dto.request.VenueRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

@Mapper
public interface VenueRepository {


    @Results(id = "venueId", value = {
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venueName", column = "venue_name")
    })
    @Select("""
                SELECT * FROM venues
                ORDER BY venue_id
                LIMIT #{size}
                OFFSET (#{page} -1) * #{size}
            """)
    List<Venue> findAllVenues(Integer page, Integer size);

    @Select("""
            SELECT COUNT(*) FROM venues
            """)
    long countAllVenues();


    @ResultMap("venueId")
    @Select("""
                INSERT INTO venues  (venue_name, location) 
                VALUES (#{venueName},#{location})
                RETURNING *
            """)
    Venue saveVenue(VenueRequest venueRequest);

    @ResultMap("venueId")
    @Select("""
                SELECT * FROM venues
                WHERE venue_id = #{venueId}
            """)
    Optional<Venue> findVenueByVenueId(Long venueId);

    @ResultMap("venueId")
    @Select("""
                UPDATE venues SET venue_name = #{req.venueName}, location = #{req.location}
                WHERE venue_id = #{venueId}
                RETURNING *
            """)
    Venue updateVenueByVenueId(Long venueId, @Param("req") VenueRequest venueRequest);

    @ResultMap("venueId")
    @Delete("""
                DELETE FROM venues 
                WHERE venue_id = #{venueId}
            """)
    int deleteVenueByVenueId(Long venueId);
}
