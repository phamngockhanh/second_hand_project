package com.kainmvc.second_hand_be.repository;

import com.kainmvc.second_hand_be.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUserName(String userName);
    boolean existsUserByUserName(String userName);
    Optional<User> findByEmail(String email);
}
