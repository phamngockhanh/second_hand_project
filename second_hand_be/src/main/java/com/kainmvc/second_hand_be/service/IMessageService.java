package com.kainmvc.second_hand_be.service;

import com.kainmvc.second_hand_be.entity.Message;

import java.util.List;

public interface IMessageService {
    Message sendMessage(Message message);
    List<Message> getMessages(Long conversationId);
}
