package org.example.message.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class MessageDTO {
    private Integer senderId;
    private Integer receiverId;
    private String content;
}
