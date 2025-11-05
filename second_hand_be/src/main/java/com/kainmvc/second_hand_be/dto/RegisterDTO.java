package com.kainmvc.second_hand_be.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterDTO {
    public String fullName;
    public String userName;
    public String password;
    public String phone;
    public String email;
}
