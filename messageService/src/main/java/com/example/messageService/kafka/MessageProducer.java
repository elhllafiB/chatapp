package com.example.messageService.kafka;

import com.example.messageService.entity.Message;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MessageProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishMessageSentEvent(Message message) {
        kafkaTemplate.send("message.sent", message);
        System.out.println("✅ Message event sent to Kafka: " + message.getContent());
    }
}
