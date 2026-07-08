package com.example.tictactoe.web.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfiguration {
    private final AuthFilter authFilter;

    public SecurityConfiguration(AuthFilter authFilter) {
        this.authFilter = authFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity.csrf(AbstractHttpConfigurer::disable) //отключение CSRF-защиту
                .authorizeHttpRequests(authFilter -> authFilter
                        .requestMatchers("/tictactoe/auth/register", "/tictactoe/auth/login").permitAll() //доступны для авторизации
                        .anyRequest().authenticated()) //другие запросы требуют авторизации
                .addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class).build(); //добавление AuthFilter перед стартом
    }
}
