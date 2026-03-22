package com.hms.hospital.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.hms.hospital.security.JwtFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .cors(cors -> {}) // ✅ Enable CORS
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                // 🔓 Public APIs
                .requestMatchers("/api/auth/**").permitAll()

                // 🔓 Doctors (view)
                .requestMatchers(HttpMethod.GET, "/api/doctors/**").permitAll()

                // 🔒 Add doctor (ADMIN only)
                .requestMatchers(HttpMethod.POST, "/api/doctors/**").hasAuthority("ADMIN")

                // 🔐 Appointment APIs (VERY IMPORTANT 🔥)
                .requestMatchers("/api/appointments/**").authenticated()

                // 🔐 Everything else
                .anyRequest().authenticated()
            )

            // 🔐 JWT Filter
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}