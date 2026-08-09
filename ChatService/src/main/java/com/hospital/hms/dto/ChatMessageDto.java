package com.hospital.hms.dto;

import lombok.Data;

@Data
public class ChatMessageDto {
    private String id;
    private String senderId;
    private String receiverId;
    private String content;
    private String type;
    private String timestamp;
}
