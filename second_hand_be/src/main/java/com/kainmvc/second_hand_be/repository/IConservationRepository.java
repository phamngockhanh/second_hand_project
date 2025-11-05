package com.kainmvc.second_hand_be.repository;

import com.kainmvc.second_hand_be.entity.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IConservationRepository extends JpaRepository<Conversation,Long> {
}
