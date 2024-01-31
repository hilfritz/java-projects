package com.zt.user.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {
    PasswordEncoder passwordEncoder = null;
    private String defaultPassword = "ZAqwsxcde@123!";
    private String defaultRootPassword = "NHytgbvfr@123!MJuyhnbgt@123!";

    @Bean
    public PasswordEncoder passwordEncoder() {
        if (passwordEncoder == null)
            passwordEncoder =  new BCryptPasswordEncoder();
        return passwordEncoder;
    }


}