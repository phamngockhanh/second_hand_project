package com.kainmvc.second_hand_be.service.mailService;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendOtpEmail(String email, String otp, String fullName) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(email);
            helper.setSubject("Mã OTP xác thực tài khoản");

            String emailContent = buildOtpEmailContent(otp, fullName);
            helper.setText(emailContent, true);

            mailSender.send(message);
            System.out.println("✅ OTP email sent successfully to: " + email);

        } catch (Exception e) {
            System.err.println("❌ Failed to send OTP email to: " + email);
            e.printStackTrace();
        }
    }

    private String buildOtpEmailContent(String otp, String fullName) {
        String greeting = (fullName != null && !fullName.isEmpty())
                ? "Xin chào " + fullName + ","
                : "Xin chào,";

        return "<!DOCTYPE html>" +
                "<html>" +
                "<head><meta charset=\"UTF-8\"></head>" +
                "<body>" +
                "<div style='font-family: Arial, sans-serif; max-width: 600px; margin: 0 auto;'>" +
                "<div style='background: #007bff; padding: 20px; text-align: center; color: white;'>" +
                "<h2>Xác Thực Tài Khoản</h2>" +
                "</div>" +
                "<div style='padding: 20px;'>" +
                "<p>" + greeting + "</p>" +
                "<p>Cảm ơn bạn đã đăng ký tài khoản. Để hoàn tất quá trình đăng ký, vui lòng sử dụng mã OTP sau:</p>" +
                "<div style='background: #f8f9fa; padding: 20px; text-align: center; font-size: 32px; font-weight: bold; letter-spacing: 10px; margin: 20px 0;'>" +
                otp +
                "</div>" +
                "<p><strong>Lưu ý:</strong> Mã OTP có hiệu lực trong vòng 5 phút.</p>" +
                "</div>" +
                "</div>" +
                "</body>" +
                "</html>";
    }
}