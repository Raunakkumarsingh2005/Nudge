package com.nudge.transcriptionservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class KeepAliveResponse {

    @JsonProperty("msg_type")
    private int messageType;

    private long  timestamp;
}
