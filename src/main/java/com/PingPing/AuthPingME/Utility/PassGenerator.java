package com.PingPing.AuthPingME.Utility;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PassGenerator {

    public final BCryptPasswordEncoder Encoder=new BCryptPasswordEncoder();

    public String HashPassword(String rawPassword)
    {
        return Encoder.encode(rawPassword);
    }
    public boolean ComparePassword(String rawPassword,String hashedPassword)
    {
        return Encoder.matches(rawPassword,hashedPassword);
    }

}
