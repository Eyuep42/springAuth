package org.demo.authapp.Services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;


@Service
public class OtpService {

    private final SecureRandom secureRandom = new SecureRandom();

    public String generateOtp() {
        int otp = 100000 + secureRandom.nextInt(900000);
        return String.valueOf(otp);
    }

    public String encodeOtp(String otp) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.encode(otp);
    }
}
