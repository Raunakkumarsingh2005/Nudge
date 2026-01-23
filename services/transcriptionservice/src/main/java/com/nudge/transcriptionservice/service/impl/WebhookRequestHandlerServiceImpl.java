package com.nudge.transcriptionservice.service.impl;

import com.nudge.transcriptionservice.dto.ErrorResponseDto;
import com.nudge.transcriptionservice.dto.WebhookEventRequestDto;
import com.nudge.transcriptionservice.service.AsyncService;
import com.nudge.transcriptionservice.service.WebhookRequestHandlerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Service
public class WebhookRequestHandlerServiceImpl implements WebhookRequestHandlerService {


    private Logger logger = LoggerFactory.getLogger(WebhookRequestHandlerServiceImpl.class);

    private final AsyncService asyncService;

    @Autowired
    private WebhookRequestHandlerServiceImpl(AsyncService asyncService) {
        this.asyncService = asyncService;
    }

    @Override
    public ResponseEntity<?> webhookHandler(WebhookEventRequestDto body) {
        if (body.getEvent().equals("meeting.rtms_started")) {
            logger.info("meeting rtms started");

            // fetch the necessary info from request
            String meetingUuid = body.getPayload().get("meeting_uuid");
            String rtmsStreamId = body.getPayload().get("rtms_stream_id");
            String serverUrl = body.getPayload().get("server_urls");

            // make an async call to create a websocket connection
            asyncService.establishWebSocketConnection(meetingUuid, rtmsStreamId, serverUrl);

            return ResponseEntity.ok().build();

        } else if (body.getEvent().equals("meeting.rtms_stopped")) {
            logger.info("Meeting rtms stopped");
            return ResponseEntity.ok().build();
        }

        // if wrong event request has been made then return error
        return new ResponseEntity<>(new ErrorResponseDto("Invalid event sent", "400"),  HttpStatus.BAD_REQUEST);
    }

}
