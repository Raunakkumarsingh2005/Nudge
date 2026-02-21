package com.nudge.meetinganalyzer.dto;


public class AiProcessingRequest {

    private String transcript;
    private String meetingUuid;

    public AiProcessingRequest() {
    }

    public AiProcessingRequest(String transcript, String meetingUuid) {
        this.transcript = transcript;
        this.meetingUuid = meetingUuid;
    }

    public String getTranscript() {
        return transcript;
    }

    public void setTranscript(String transcript) {
        this.transcript = transcript;
    }

    public String getMeetingUuid() {
        return meetingUuid;
    }

    public void setMeetingUuid(String meetingUuid) {
        this.meetingUuid = meetingUuid;
    }
}
