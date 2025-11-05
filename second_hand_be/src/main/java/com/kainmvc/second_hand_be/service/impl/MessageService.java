package com.kainmvc.second_hand_be.service.impl;

import com.kainmvc.second_hand_be.entity.Message;
import com.kainmvc.second_hand_be.repository.IMessageRepository;
import com.kainmvc.second_hand_be.service.IMessageService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService implements IMessageService {
    private final IMessageRepository messageRepository;
    public MessageService( IMessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @Override
    public Message sendMessage(Message message) {
        return messageRepository.save(message);
    }

    @Override
    public List<Message> getMessages(Long conversationId) {
        return messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId);
    }
}
