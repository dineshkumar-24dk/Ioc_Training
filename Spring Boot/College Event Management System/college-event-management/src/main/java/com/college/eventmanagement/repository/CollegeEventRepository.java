package com.college.eventmanagement.repository;

import com.college.eventmanagement.entity.CollegeEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface CollegeEventRepository extends JpaRepository<CollegeEvent, Long> {
    List<CollegeEvent> findAllByOrderByEventDateTimeAsc();
    List<CollegeEvent> findByEventDateTimeAfterOrderByEventDateTimeAsc(LocalDateTime now);\n    long countByEventDateTimeAfter(LocalDateTime now);
}
