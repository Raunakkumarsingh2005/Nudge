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
public class ClientReadyAckMessage {
    @JsonProperty("msg_type")
    private int messageType;

    @JsonProperty("rtms_stream_id")
    private String rtmsStreamId;
}
