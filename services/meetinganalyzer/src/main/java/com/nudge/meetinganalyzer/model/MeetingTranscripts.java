package com.nudge.meetinganalyzer.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class MeetingTranscripts {

    @Id
    private String meetingUuid;
    private String userId;
    private String transcripts;
    private LocalDateTime createdOn;
}
