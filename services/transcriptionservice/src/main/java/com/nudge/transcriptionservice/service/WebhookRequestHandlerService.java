package com.nudge.transcriptionservice.service;

import com.nudge.transcriptionservice.dto.WebhookEventRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface WebhookRequestHandlerService {

    public ResponseEntity<?> webhookHandler(WebhookEventRequestDto body);
}
