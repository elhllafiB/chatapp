package com.example.messageService.controller;

import com.example.messageService.dto.MessageRequestDTO;
import com.example.messageService.dto.MessageResponseDTO;
import com.example.messageService.entity.Message;
import com.example.messageService.mapper.MessageMapper;
import com.example.messageService.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/messages")
public class MessageController {

    private final MessageService msgService;

    public MessageController(MessageService msgService) {
        this.msgService = msgService;
    }

    @PostMapping
    public ResponseEntity<MessageResponseDTO> sendMessage(@RequestBody MessageRequestDTO dto) {
        Message msg = MessageMapper.toEntity(dto);
        Message savedMsg = msgService.sendMessage(msg);
        return ResponseEntity.ok(MessageMapper.toResponseDTO(savedMsg));
    }


//    @PostMapping
//    public ResponseEntity<MessageResponseDTO> sendMessage(@RequestBody MessageRequestDTO dto) {
//        // 1️⃣ Convert DTO en entity
//        Message msg = MessageMapper.toEntity(dto);
//
//        // 2️⃣ Sauvegarder le message avec le service
//        Message savedMsg = msgService.sendMessage(msg);
//
//        // 3️⃣ Convertir l'entity sauvegardée en ResponseDTO
//        MessageResponseDTO responseDTO = MessageMapper.toResponseDTO(savedMsg);
//
//        // 4️⃣ Retourner le DTO en réponse HTTP
//        return ResponseEntity.ok(responseDTO);
//    }

    @GetMapping("/conversation")
    public ResponseEntity<List<MessageResponseDTO>> getConversation(
            @RequestParam Long senderId,
            @RequestParam Long receiverId) {

        List<Message> messages = msgService.getConversation(senderId, receiverId);

        // Utilisation du mapper pour transformer chaque Message en DTO
        List<MessageResponseDTO> responses = messages.stream()
                .map(MessageMapper::toResponseDTO)
                .toList();

        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageResponseDTO> updateMsg(@PathVariable Long id, @RequestBody MessageRequestDTO newMsg){
        Message msg = msgService.editMesssage(id,newMsg);
        return ResponseEntity.ok(MessageMapper.toResponseDTO(msg));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<MessageResponseDTO> markMessageAsRead(@PathVariable Long id) {
        Message msg = msgService.markAsRead(id);
        return ResponseEntity.ok(MessageMapper.toResponseDTO(msg));
    }


}
