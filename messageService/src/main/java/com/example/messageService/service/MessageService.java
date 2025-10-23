package com.example.messageService.service;

import com.example.messageService.dto.MessageRequestDTO;
import com.example.messageService.dto.MessageResponseDTO;
import com.example.messageService.entity.Message;
import com.example.messageService.feign.ChatServiceClient;
import com.example.messageService.feign.UserServiceClient;
import com.example.messageService.kafka.MessageProducer;
import com.example.messageService.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final ChatServiceClient chatServiceClient;
    private final MessageRepository msgRepo;
    private final MessageProducer messageProducer;
    private final UserServiceClient userServiceClient;


    // Envoyer un message
    public Message sendMessage(Message msg) {
        // 1️⃣ Vérifier que le sender existe
        if (!userServiceClient.userExists(msg.getSenderId())) {
            throw new RuntimeException("Sender not found");
        }

        // 2️⃣ Vérifier que le receiver existe
        if (!userServiceClient.userExists(msg.getReceiverId())) {
            throw new RuntimeException("Receiver not found");
        }

        // 3️⃣ Vérifier qu’une conversation existe entre eux (optionnel)
        boolean chatExists = chatServiceClient.chatExistsBetween(msg.getSenderId(), msg.getReceiverId());
        if (!chatExists) {
            throw new RuntimeException("Chat not found");
        }

        // 4️⃣ Enregistrer le message
        msg.setSentAt(LocalDateTime.now());
        msg.setRead(false);
        Message saved = msgRepo.save(msg);

        // 5️⃣ Publier un événement Kafka "message.sent"
        messageProducer.publishMessageSentEvent(saved);

        return saved;
    }


    //voir tous les messages
    public List<Message> getConversation(Long senderId, Long receiverId) {
        return msgRepo.findBySenderIdAndReceiverId(senderId, receiverId);
    }



    // modifier un message
    public Message editMesssage(Long msgId, MessageRequestDTO newData){
        Message msg = msgRepo.findById(msgId)
                .orElseThrow(() -> new RuntimeException("message not found"));

        msg.setContent(newData.getContent());
        return msgRepo.save(msg);
    }




    //marquer comme lu
    public Message markAsRead(Long messageId) {
        Message msg = msgRepo.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        msg.setRead(true);
        return msgRepo.save(msg);
    }
}

