package com.nudge.meetinganalyzer.controller;

import com.nudge.meetinganalyzer.dto.AiProcessingRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private static final Logger logger = LoggerFactory.getLogger(ChatsController.class);

    private final KafkaTemplate<String, AiProcessingRequest> kafkaTemplate;

    public ChatController(KafkaTemplate<String, AiProcessingRequest> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestBody AiProcessingRequest request) {
        logger.info("sending message to meeting_analyzer_topic");
        kafkaTemplate.send("meeting_analyzer_topic", request);
        return "Message sent to meeting_analyzer_topic";
    }
}
