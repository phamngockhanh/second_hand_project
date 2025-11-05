package com.kainmvc.second_hand_be.repository;

import com.kainmvc.second_hand_be.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IMessageRepository extends JpaRepository<Message,Long> {
    List<Message> findByConversationIdOrderByCreatedAtAsc(Long conversationId);
}
