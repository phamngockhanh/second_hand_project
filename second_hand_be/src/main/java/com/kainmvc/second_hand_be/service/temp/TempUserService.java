package com.kainmvc.second_hand_be.service.temp;

import com.google.gson.Gson;
import com.kainmvc.second_hand_be.dto.RegisterDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class TempUserService {
    @Autowired
    private StringRedisTemplate redisTemplate;

    private static final String PREFIX = "temp_user:";

    public void saveTempUser(RegisterDTO dto) {
        String key = PREFIX + dto.getEmail();
        // Lưu JSON chuỗi hóa của DTO
        redisTemplate.opsForValue().set(key, new Gson().toJson(dto), 10, TimeUnit.MINUTES);
    }

    public RegisterDTO getTempUser(String email) {
        String json = redisTemplate.opsForValue().get(PREFIX + email);
        return json != null ? new Gson().fromJson(json, RegisterDTO.class) : null;
    }

    public void removeTempUser(String email) {
        redisTemplate.delete(PREFIX + email);
    }
}
