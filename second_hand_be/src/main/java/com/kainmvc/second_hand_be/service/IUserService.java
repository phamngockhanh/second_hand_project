package com.kainmvc.second_hand_be.service;

import com.kainmvc.second_hand_be.dto.RegisterDTO;
import com.kainmvc.second_hand_be.entity.User;

import java.util.Optional;

public interface IUserService {
    User register(RegisterDTO registerDTO);
    Optional<User> findByUserName(String userName);
}
