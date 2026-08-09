package com.hospital.hms.repository;

import com.hospital.hms.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, String> {
    
    @Query("SELECT cm FROM ChatMessage cm WHERE " +
           "(cm.senderId = :user1 AND cm.receiverId = :user2) OR " +
           "(cm.senderId = :user2 AND cm.receiverId = :user1) " +
           "ORDER BY cm.timestamp ASC")
    List<ChatMessage> findChatHistory(@Param("user1") String user1, @Param("user2") String user2);
    
    List<ChatMessage> findBySenderIdOrderByTimestampDesc(String senderId);
}

