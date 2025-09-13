package com.example.demo.repository;


import com.example.demo.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Integer> {

    @Query("""
        SELECT e FROM Event e 
        JOIN e.client c 
        JOIN c.rms rm 
        WHERE rm.rmId = :rmId AND e.status = 'ACTIVE' 
        ORDER BY e.eventDate ASC
    """)
    List<Event> findPriorityEventsByRmId(Integer rmId);
}