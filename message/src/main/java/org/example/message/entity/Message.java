package org.example.message.entity;

import jakarta.persistence.*;
import org.example.message.model.Utilisateur;

import java.util.Date;

@Entity
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer messageId;

    private Integer senderId;
    private Integer receiverId;
    private String content;
    private Date timestamp;
    private Boolean isRead;

    @Transient
    private Utilisateur senderUser;  // ✅ Meilleur nom

    @Transient
    private Utilisateur receiverUser; // ✅ Meilleur nom

    // 🔹 Constructeurs
    public Message() {}

    public Message(Integer senderId, Integer receiverId, String content, Date timestamp, Boolean isRead) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.content = content;
        this.timestamp = timestamp;
        this.isRead = isRead;
    }

    // 🔹 Getters et Setters
    public Integer getMessageId() { return messageId; }
    public void setMessageId(Integer messageId) { this.messageId = messageId; }

    public Integer getSenderId() { return senderId; }
    public void setSenderId(Integer senderId) { this.senderId = senderId; }

    public Integer getReceiverId() { return receiverId; }
    public void setReceiverId(Integer receiverId) { this.receiverId = receiverId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }

    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }

    public Utilisateur getSenderUser() { return senderUser; }
    public void setSenderUser(Utilisateur senderUser) { this.senderUser = senderUser; }

    public Utilisateur getReceiverUser() { return receiverUser; }
    public void setReceiverUser(Utilisateur receiverUser) { this.receiverUser = receiverUser; }
}



