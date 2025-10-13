package org.example.notification.controller;


import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class NotificationController {

    //app/sendMessage
    @MessageMapping("/sendMessage")
    @SendTo("/topic/personne")
    public String sendMessage(String message) {
        System.out.println("message est : "+message);
        return message;
    }

}
