package com.kainmvc.second_hand_be.repository;

import com.kainmvc.second_hand_be.entity.UserAction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUserActionRepository extends JpaRepository <UserAction, Long> {
}
