package com.hospital.hms.repository;

import com.hospital.hms.entity.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChatRoomRepository extends JpaRepository<ChatRoom, String> {
    
    @Query("SELECT cr FROM ChatRoom cr WHERE " +
           "(cr.participantOne = :userId OR cr.participantTwo = :userId) " +
           "AND cr.status = 'ACTIVE'")
    List<ChatRoom> findUserChatRooms(@Param("userId") String userId);
    
    @Query("SELECT cr FROM ChatRoom cr WHERE " +
           "((cr.participantOne = :user1 AND cr.participantTwo = :user2) OR " +
           "(cr.participantOne = :user2 AND cr.participantTwo = :user1)) " +
           "AND cr.status = 'ACTIVE'")
    Optional<ChatRoom> findExistingRoom(@Param("user1") String user1, @Param("user2") String user2);
}
