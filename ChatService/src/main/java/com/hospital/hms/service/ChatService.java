package com.hospital.hms.service;

import com.hospital.hms.dto.ChatMessageDto;
import com.hospital.hms.entity.ChatMessage;
import com.hospital.hms.entity.ChatRoom;
import com.hospital.hms.repository.ChatMessageRepository;
import com.hospital.hms.repository.ChatRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatMessageRepository chatMessageRepository;
    private final ChatRoomRepository chatRoomRepository;

    public ChatMessage saveMessage(ChatMessageDto dto) {
        ChatMessage message = ChatMessage.builder()
                .senderId(dto.getSenderId())
                .receiverId(dto.getReceiverId())
                .content(dto.getContent())
                .type(dto.getType() != null ? dto.getType() : "CHAT")
                .build();

        ChatMessage saved = chatMessageRepository.save(message);

        // Update chat room last message
        updateChatRoomLastMessage(dto.getSenderId(), dto.getReceiverId(), dto.getContent());

        return saved;
    }

    private void updateChatRoomLastMessage(String senderId, String receiverId, String content) {
        chatRoomRepository.findExistingRoom(senderId, receiverId).ifPresent(room -> {
            room.setLastMessage(content);
            room.setLastMessageTime(LocalDateTime.now());
            chatRoomRepository.save(room);
        });
    }

    public List<ChatMessage> getChatHistory(String user1, String user2) {
        return chatMessageRepository.findChatHistory(user1, user2);
    }

    public List<ChatRoom> getUserChatRooms(String userId) {
        return chatRoomRepository.findUserChatRooms(userId);
    }

    public ChatRoom createOrGetChatRoom(String participantOne, String participantTwo) {
        return chatRoomRepository.findExistingRoom(participantOne, participantTwo)
                .orElseGet(() -> {
                    ChatRoom newRoom = ChatRoom.builder()
                            .participantOne(participantOne)
                            .participantTwo(participantTwo)
                            .build();
                    return chatRoomRepository.save(newRoom);
                });
    }

    public ChatRoom closeChatRoom(String roomId) {
        ChatRoom room = chatRoomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Chat room not found"));
        room.setStatus("CLOSED");
        return chatRoomRepository.save(room);
    }
}
