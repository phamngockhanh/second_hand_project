package com.kainmvc.second_hand_be.repository;

import com.kainmvc.second_hand_be.entity.ConversationMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IConservationMemberRepository extends JpaRepository<ConversationMember,Long> {
}
