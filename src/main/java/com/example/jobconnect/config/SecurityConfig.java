package com.example.jobconnect.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // ✅ Bean for PasswordEncoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ✅ Modern Lambda DSL syntax for Spring Boot 3 / Security 6+
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // ✅ modern style for disabling CSRF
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
            .formLogin(form -> form.disable()) // ✅ new Lambda style
            .httpBasic(basic -> basic.disable()); // ✅ new Lambda style

        return http.build();
    }
}
