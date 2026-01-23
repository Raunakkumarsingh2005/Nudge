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
public class MediaHandshakeResponse {

//    {
//        "msg_type": 4,
//            "protocol_version": 1,
//            "status_code": 0,
//            "reason": "",
//            "sequence": 0,
//            "payload_encrypted": true,
//            "media_params": {
//        "transcript": {
//            "content_type": 5
//        }
//    }
//    }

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
    private String mediaServer;

    @JsonProperty("payload_encrypted")
    private boolean payloadEncrypted;

    @JsonProperty("media_params")
    private Map<String, Object> mediaParams;

}

