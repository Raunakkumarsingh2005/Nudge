package com.nudge.transcriptionservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
public class WebhookEventRequestDto {
    private String event;
    private Map<String, String>  payload;
    private long event_ts;
}


