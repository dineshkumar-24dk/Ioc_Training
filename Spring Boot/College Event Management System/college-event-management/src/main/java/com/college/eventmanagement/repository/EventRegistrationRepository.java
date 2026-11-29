package com.college.eventmanagement.repository;

import com.college.eventmanagement.entity.EventRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRegistrationRepository extends JpaRepository<EventRegistration, Long> {
    long countByEventId(Long eventId);
    boolean existsByEventIdAndStudentUsername(Long eventId, String studentUsername);
    List<EventRegistration> findByStudentUsernameOrderByRegisteredAtDesc(String studentUsername);
    List<EventRegistration> findByEventIdOrderByRegisteredAtAsc(Long eventId);
}
