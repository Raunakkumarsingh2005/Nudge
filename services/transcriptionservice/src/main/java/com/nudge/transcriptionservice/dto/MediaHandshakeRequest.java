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
public class MediaHandshakeRequest {

    @JsonProperty("msg_type")
    private int msgType;

    @JsonProperty("protocol_version")
    private int protocolVersion;

    @JsonProperty("sequence")
    private int sequence;

    @JsonProperty("meeting_uuid")
    private String meetingUuid;

    @JsonProperty("rtms_stream_id")
    private String rtmsStreamId;

    @JsonProperty("signature")
    private String signature;

    @JsonProperty("media_type")
    private int mediaType;

}
