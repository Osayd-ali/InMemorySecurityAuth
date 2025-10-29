 package com.chrishield.sec_sample.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

    // UserDetailsService is a core interface in Spring Security
    // that is responsible for loading user-specific data.

    // When someone tries to log in, Spring calls your
    // UserDetailsService to find out who they are.

    // It answers the critical question: Given a username,
    // what are this user’s credentials and roles?

    // The "{noop}" prefix indicates that the password is stored in plain text.

    @Bean
    public UserDetailsService users() {

        return new InMemoryUserDetailsManager(
                User.withUsername("user1")
                        .password("{noop}password")
                        .roles("USER")
                        .build(),
                User.withUsername("user2")
                        .password("{noop}password")
                        .roles("ADMIN")
                        .build()
        );
    }
}
