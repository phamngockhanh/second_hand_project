package com.kainmvc.second_hand_be.repository;

import com.kainmvc.second_hand_be.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPostRepository extends JpaRepository<Post,Long> {
}
