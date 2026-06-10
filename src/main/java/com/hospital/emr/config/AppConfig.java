package com.hospital.emr.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Application-level bean configuration.
 * Provides the BCryptPasswordEncoder bean for password hashing.
 */
@Configuration
public class AppConfig {

    /**
     * BCrypt password encoder used to hash passwords during registration
     * and verify passwords during login.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
