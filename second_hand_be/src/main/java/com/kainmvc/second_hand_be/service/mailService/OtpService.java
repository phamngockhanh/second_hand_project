package com.kainmvc.second_hand_be.service.mailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Random;

@Service
public class OtpService {

    private final StringRedisTemplate redisTemplate;

    @Autowired
    public OtpService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public String generateOtp(String email) {
        String otp = String.valueOf(new Random().nextInt(999999));
        redisTemplate.opsForValue().set(email, otp, Duration.ofMinutes(5));
        return otp;
    }

    public boolean validateOtp(String email, String otp) {
        String cachedOtp = redisTemplate.opsForValue().get(email);
        return otp.equals(cachedOtp);
    }

    public void clearOtp(String email){
        redisTemplate.delete(email);
    }
}
