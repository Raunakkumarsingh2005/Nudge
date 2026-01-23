package com.nudge.transcriptionservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class MeetingTranscript {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID transcriptionId;
    // Intentionally stored as a raw user identifier (denormalized) instead of a JPA relationship
    // we will get userId from UserService
    private UUID userId;
    private String transcription;
    private String title;
    private String meetingUuid;
    private String rtmsStreamId;
    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdOn;
}
