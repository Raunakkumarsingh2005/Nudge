package com.nudge.transcriptionservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SignalingHandshakeRequest {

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

    public SignalingHandshakeRequest(int msgType, int protocolVersion, int sequence, String meetingUuid, String rtmsStreamId, String signature) {
        this.msgType = msgType;
        this.protocolVersion = protocolVersion;
        this.sequence = sequence;
        this.meetingUuid = meetingUuid;
        this.rtmsStreamId = rtmsStreamId;
        this.signature = signature;
    }
}
