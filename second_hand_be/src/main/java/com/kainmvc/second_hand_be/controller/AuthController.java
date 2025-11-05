    package com.kainmvc.second_hand_be.controller;

    import com.kainmvc.second_hand_be.dto.LoginDTO;
    import com.kainmvc.second_hand_be.dto.OtpDTO;
    import com.kainmvc.second_hand_be.dto.RegisterDTO;
    import com.kainmvc.second_hand_be.entity.User;
    import com.kainmvc.second_hand_be.service.IUserService;
    import com.kainmvc.second_hand_be.service.impl.UserService;
    import com.kainmvc.second_hand_be.service.mailService.EmailService;
    import com.kainmvc.second_hand_be.service.mailService.OtpService;
    import com.kainmvc.second_hand_be.service.temp.TempUserService;
    import com.kainmvc.second_hand_be.util.JwtUtil;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.security.core.Authentication;
    import java.util.HashMap;
    import java.util.Map;

    @RestController
    @RequestMapping("/api/auth")
    public class AuthController {
    private final IUserService userService;
        private final PasswordEncoder passwordEncoder;
        private final JwtUtil jwtUtil;
        private final OtpService otpService;
        private final EmailService emailService;
        private final TempUserService tempUserService;

        public AuthController(UserService userService, PasswordEncoder passwordEncoder, JwtUtil jwtUtil, OtpService otpService, EmailService emailService, TempUserService tempUserService) {
            this.userService = userService;
            this.passwordEncoder = passwordEncoder;
            this.jwtUtil = jwtUtil;
            this.otpService = otpService;
            this.emailService = emailService;
            this.tempUserService = tempUserService;
        }
        @PostMapping("/register")
        public ResponseEntity<?> register(@RequestBody RegisterDTO registerDTO) {
            String otp = otpService.generateOtp(registerDTO.getEmail());

            tempUserService.saveTempUser(registerDTO);

            emailService.sendOtpEmail(registerDTO.getEmail(), otp, registerDTO.getFullName());

            return ResponseEntity.ok(Map.of(
                    "email", registerDTO.getEmail(),
                    "message", "OTP sent. Please verify to complete registration."
            ));
        }


        @PostMapping("/verify-otp")
        public ResponseEntity<?> verifyOtp(@RequestBody OtpDTO otpDTO) {
            boolean isValid = otpService.validateOtp(otpDTO.getEmail(), otpDTO.getOtp());

            if (!isValid) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Invalid OTP"));
            }

            // Lấy thông tin đăng ký tạm từ Redis
            RegisterDTO tempUser = tempUserService.getTempUser(otpDTO.getEmail());
            if (tempUser == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "No registration data found"));
            }

            // Lưu user thật vào DB
            User user = userService.register(tempUser);

            // Xoá dữ liệu tạm
            tempUserService.removeTempUser(otpDTO.getEmail());
            otpService.clearOtp(otpDTO.getEmail());

            return ResponseEntity.ok(Map.of(
                    "message", "Registration successful",
                    "user", user
            ));
        }


        @PostMapping("/login")
        public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO){
            User user = userService.findByUserName(loginDTO.getUserName())
                    .orElseThrow(()->new RuntimeException("User Not Found"));

            if(!passwordEncoder.matches(loginDTO.getPassword(), user.getPasswordHash())){
                return ResponseEntity.status(401).body("Invalid credentials");
            }
            String token = jwtUtil.generateToken(user.getUserName(), user.getRole().getRoleName(),user.getId());
            return new ResponseEntity<>(token,HttpStatus.OK);
        }


        @GetMapping("/me")
        public ResponseEntity<?> getCurrentUser(Authentication authentication) {
            String username = authentication.getName();
            User user = userService.findByUserName(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Map<String, Object> response = new HashMap<>();
            response.put("userName", user.getUserName());
            response.put("email", user.getEmail());
            response.put("role", user.getRole().getRoleName());
            response.put("userId", user.getId());
            System.out.println("Username from JWT: " + username);
            return ResponseEntity.ok(response);
        }

    }
