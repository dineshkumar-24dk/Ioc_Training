package com.college.eventmanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "event_registrations",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_event_student",
        columnNames = {"event_id", "student_username"}
    )
)
public class EventRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "event_id")
    private CollegeEvent event;

    @Column(name = "student_username", nullable = false)
    private String studentUsername;

    private LocalDateTime registeredAt;

    @PrePersist
    public void onCreate() {
        if (registeredAt == null) registeredAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public CollegeEvent getEvent() { return event; }
    public void setEvent(CollegeEvent event) { this.event = event; }
    public String getStudentUsername() { return studentUsername; }
    public void setStudentUsername(String studentUsername) { this.studentUsername = studentUsername; }
    public LocalDateTime getRegisteredAt() { return registeredAt; }
}
