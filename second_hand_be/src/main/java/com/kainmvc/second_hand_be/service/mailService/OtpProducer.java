package com.kainmvc.second_hand_be.service.mailService;


import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OtpProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OtpProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOtp(String email, String otp){
        String message = "{ \"email\": \"" + email + "\", \"otp\": \"" + otp + "\" }";
        kafkaTemplate.send("otp-topic",message);
    }
}
