package com.kainmvc.second_hand_be.service.impl;

import com.kainmvc.second_hand_be.config.SecurityConfig;
import com.kainmvc.second_hand_be.dto.RegisterDTO;
import com.kainmvc.second_hand_be.entity.Role;
import com.kainmvc.second_hand_be.entity.User;
import com.kainmvc.second_hand_be.enums.UserStatus;
import com.kainmvc.second_hand_be.repository.IRoleRepository;
import com.kainmvc.second_hand_be.repository.IUserRepository;
import com.kainmvc.second_hand_be.service.IUserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService implements IUserService {
    private final IUserRepository userRepository;
    private final IRoleRepository roleRepository;
    private final SecurityConfig passwordEncoderConfig;

    public UserService(IUserRepository userRepository, IRoleRepository roleRepository, SecurityConfig passwordEncoderConfig) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoderConfig = passwordEncoderConfig;
    }

    @Override
    public User register(RegisterDTO registerDTO) {
        if(userRepository.existsUserByUserName(registerDTO.getUserName())){
            throw new RuntimeException("Email existed");
        }

        Role defaultRole = roleRepository.findByRoleName("ROLE_USER").orElseThrow(()->new RuntimeException("ROLE_USER is not exist in DB"));
        User user = new User();
        user.setFullName(registerDTO.getFullName());
        user.setUserName(registerDTO.getUserName());
        user.setPasswordHash(passwordEncoderConfig.passwordEncoder().encode(registerDTO.getPassword()));
        user.setRole(defaultRole);
        user.setEmail(registerDTO.getEmail());
        user.setStatus(UserStatus.INACTIVE);
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findByUserName(String userName) {
        return userRepository.findByUserName(userName);
    }


}
