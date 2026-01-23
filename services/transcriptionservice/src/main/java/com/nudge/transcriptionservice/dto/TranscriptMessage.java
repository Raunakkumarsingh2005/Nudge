package com.nudge.transcriptionservice.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TranscriptMessage {

    @JsonProperty("msg_type")
    private int messageType;

    @JsonProperty("content")
    private Map<String, Object> content;
}
