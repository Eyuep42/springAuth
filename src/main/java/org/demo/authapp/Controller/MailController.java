package org.demo.authapp.Controller;

import org.demo.authapp.Services.EmailService;
import org.demo.authapp.Services.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/otp")
public class MailController {
    @Autowired
    private EmailService emailService;


    @Autowired
    private OtpService otpService;

    @PostMapping("/sendOtp")
    public String sendOtp(@RequestParam String to) {
        String otp = otpService.generateOtp();
        emailService.sendEmail(to, "Your OTP Code", "Your OTP is: " + otp);
        return "OTP sent successfully!";
    }
}
