package com.hpexpress.server.controller;

import com.hpexpress.server.dto.UserDTO;
import com.hpexpress.server.model.User;
import com.hpexpress.server.repository.UserRepository;
import com.hpexpress.server.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    // ================= SEND OTP =================
    @PostMapping("/send_otp")
    public ResponseEntity<?> sendOtp(@RequestBody OtpRequest request) {

        Optional<User> userOpt = userRepository.findByPhone(request.phone());

        User user;
        if (userOpt.isPresent()) {
            user = userOpt.get();
        } else {
            // إذا لم يكن مسجل، نسجل تلقائيًا باسم افتراضي
            user = new User();
            user.setPhone(request.phone());
            user.setName("User"); // اسم افتراضي
            user.setRole("client"); // دور افتراضي
            user.setActive(true);
        }

        // توليد كود OTP عشوائي 6 أرقام
        String otpCode = String.valueOf((int)(Math.random() * 900000) + 100000);
        user.setOtpCode(otpCode);
        user.setOtpExpiry(Instant.now().plusSeconds(5 * 60)); // صلاحية 5 دقائق
        userRepository.save(user);

        // هنا يمكنك إرسال OTP عبر SMS أو email إذا أردت
        System.out.println("OTP for " + request.phone() + ": " + otpCode);

        return ResponseEntity.ok("OTP sent successfully");
    }

    // ================= VERIFY OTP =================
    @PostMapping("/verify_otp")
    public ResponseEntity<?> verifyOtp(@RequestBody OtpRequest request) {

        Optional<User> userOpt = userRepository.findByPhone(request.phone());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Phone not registered");
        }

        User user = userOpt.get();

        if (user.getOtpCode() == null || user.getOtpExpiry() == null || Instant.now().isAfter(user.getOtpExpiry())) {
            return ResponseEntity.status(400).body("OTP expired or not set");
        }

        if (!user.getOtpCode().equals(request.otpCode())) {
            return ResponseEntity.status(400).body("Incorrect OTP");
        }

        // نجاح التحقق، مسح OTP
        user.setOtpCode(null);
        user.setOtpExpiry(null);
        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getId(), user.getRole());

        return ResponseEntity.ok(
                new LoginResponse(
                        token,
                        new UserDTO(user.getId(), user.getName(), user.getPhone(), user.getRole())
                )
        );
    }

    // ================= RECORDS =================
    public record OtpRequest(String phone, String otpCode) {}
    public record LoginResponse(String token, UserDTO user) {}
}