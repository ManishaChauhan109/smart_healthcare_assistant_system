package com.hospital.hms.controller;

import com.hospital.hms.dto.ChatMessageDto;
import com.hospital.hms.dto.CreateRoomRequest;
import com.hospital.hms.entity.ChatMessage;
import com.hospital.hms.entity.ChatRoom;
import com.hospital.hms.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/public")
    public ChatMessage sendMessage(@Payload ChatMessageDto chatMessage) {
        return chatService.saveMessage(chatMessage);
    }

    @GetMapping("/chat/history/{user1}/{user2}")
    @ResponseBody
    public List<ChatMessage> getChatHistory(@PathVariable String user1, @PathVariable String user2) {
        return chatService.getChatHistory(user1, user2);
    }

    @GetMapping("/chat/rooms/{userId}")
    @ResponseBody
    public List<ChatRoom> getUserChatRooms(@PathVariable String userId) {
        return chatService.getUserChatRooms(userId);
    }

    @PostMapping("/chat/room")
    @ResponseBody
    public ChatRoom createOrGetChatRoom(@RequestBody CreateRoomRequest request) {
        return chatService.createOrGetChatRoom(request.participantOne(), request.participantTwo());
    }

    @PutMapping("/chat/room/{roomId}/close")
    @ResponseBody
    public ChatRoom closeChatRoom(@PathVariable String roomId) {
        return chatService.closeChatRoom(roomId);
    }
}


