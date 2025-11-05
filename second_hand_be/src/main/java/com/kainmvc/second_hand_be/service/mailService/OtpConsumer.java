//package com.kainmvc.second_hand_be.service.mailService;
//
//
//import org.json.JSONObject;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Service;
//@Service
//public class OtpConsumer {
//    private EmailService emailService;
//    @KafkaListener(topics = "otp-topic", groupId="otp-group")
//    public void listenOtpTopic(String message){
//        JSONObject json = new JSONObject(message);
//        String email = json.getString("email");
//        String otp = json.getString("otp");
//        String fullName = json.getString("fullName");
//
//        emailService.sendOtpEmail(email,otp,fullName);
//    }
//}
