package org.example.message.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;


@Data
@Getter
@Setter
public class msgDTO {


    private Integer messageId;

    private Integer senderId;
    private Integer receiverId;
    private String content;
    private Date timestamp;
    private Boolean isRead;
}
