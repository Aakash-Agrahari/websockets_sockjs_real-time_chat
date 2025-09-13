package com.chat.app.controller;

import com.chat.app.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {

    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(@Payload ChatMessage message) {
        //messagingTemplate.convertAndSend("/topic/messages", message);
        //return new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(message);
        return message;
    }


    @GetMapping("/chat")
    public String chat() {
        return "chat";
    }

}
