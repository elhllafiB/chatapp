package org.example.chat.model;

import java.util.Date;

public class Message {


    private Integer messageId;
    private Integer senderId;
    private Integer receiverId;
    private String content;
    private Date timestamp;
    private Boolean isRead;


    // 🔹 Constructeur vide (obligatoire pour certaines libs comme Hibernate, Jackson, etc.)
    public Message() {
    }
    // 🔹 Constructeur avec tous les paramètres
    public Message(Integer messageId, Integer senderId, Integer receiverId, String content, Date timestamp, Boolean isRead) {
        this.messageId = messageId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.content = content;
        this.timestamp = timestamp;
        this.isRead = isRead;
    }
    // 🔹 Getters et Setters
    public Integer getMessageId() {
        return messageId;
    }

    public void setMessageId(Integer messageId) {
        this.messageId = messageId;
    }

    public Integer getSenderId() {
        return senderId;
    }

    public void setSenderId(Integer senderId) {
        this.senderId = senderId;
    }

    public Integer getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(Integer receiverId) {
        this.receiverId = receiverId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }

    // 🔹 Optionnel : méthode toString() pratique pour le debug
    @Override
    public String toString() {
        return "Message{" +
                "messageId=" + messageId +
                ", senderId=" + senderId +
                ", receiverId=" + receiverId +
                ", content='" + content + '\'' +
                ", timestamp=" + timestamp +
                ", isRead=" + isRead +
                '}';
    }


}
