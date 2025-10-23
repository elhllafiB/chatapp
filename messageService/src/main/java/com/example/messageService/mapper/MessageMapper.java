package com.example.messageService.mapper;

import com.example.messageService.dto.MessageRequestDTO;
import com.example.messageService.dto.MessageResponseDTO;
import com.example.messageService.entity.Message;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
public class MessageMapper {

    public static MessageRequestDTO toRequestDTO(Message msg) {
        if (msg == null) return null;

        return new MessageRequestDTO(
                msg.getSenderId(),
                msg.getReceiverId(),
                msg.getContent()
        );
    }

    public static MessageResponseDTO toResponseDTO(Message msg) {
        if (msg == null) return null;

        return new MessageResponseDTO(
                msg.getId(),
                msg.getSenderId(),
                msg.getReceiverId(),
                msg.getContent(),
                msg.getSentAt(),
                msg.isRead()
        );
    }



    public static Message toEntity(MessageRequestDTO dto) {
        if (dto == null) return null;

        Message msg = new Message();
        msg.setSenderId(dto.getSenderId());
        msg.setReceiverId(dto.getReceiverId());
        msg.setContent(dto.getContent());
        return msg;
    }

}
