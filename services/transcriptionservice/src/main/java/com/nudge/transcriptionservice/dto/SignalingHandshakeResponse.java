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
public class SignalingHandshakeResponse {

    @JsonProperty("msg_type")
    private int msgType;

    @JsonProperty("protocol_version")
    private int protocolVersion;

    @JsonProperty("sequence")
    private int sequence;

    @JsonProperty("status_code")
    private int statusCode;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("media_server")
    private Map<String, Map<String, String>> mediaServer;

}
