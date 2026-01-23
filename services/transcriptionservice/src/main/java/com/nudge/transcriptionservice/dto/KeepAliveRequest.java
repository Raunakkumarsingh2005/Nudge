package com.nudge.transcriptionservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class KeepAliveRequest {
    @JsonProperty("msg_type")
    private int messageType;

    private long  timestamp;
}
