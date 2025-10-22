package com.example.jobconnect.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // ✅ Bean for PasswordEncoder — fixes your "No qualifying bean" error
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ✅ Allow public access to specific endpoints
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable() // Disable CSRF for testing in Postman
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                    "/", 
                                    "/dashboard",
                                "/api/users/**",
                                "/api/jobs/**",
                                "/api/jobsearch/**",
                                "/api/sms/**",
                                "/search/**",
                                "/sms/**",
                                "/jobs/**",
                                "/users/**",
                                 "/api/**", 
                                 "/css/**",
                                  "/js/**", 
                                  "/images/**"
                        ).permitAll()
                        .anyRequest().permitAll()
                )
                        .formLogin(form ->form.disable())
                        .httpBasic(basic -> basic.disable()); // optional for simple auth testing

        return http.build();
    }
}



