package com.kainmvc.second_hand_be.repository;

import com.kainmvc.second_hand_be.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ILikeRepository extends JpaRepository<Like, Long> {
}
