package com.example.PixelCartP2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.PixelCartP2.repository.UserRepo;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

        private final UserRepo userRepository;

        public WebSecurityConfig(UserRepo userRepository) {
                this.userRepository = userRepository;
        }

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                .csrf(csrf -> csrf.disable()) // Disable CSRF for development (enable in production)
                                .authorizeHttpRequests((requests) -> requests
                                                .requestMatchers("/", "/index", "/about", "/contact", "/PC", "/console",
                                                                "/gear",
                                                                "/Product-details/**", "/register", "/signin",
                                                                "/signup")
                                                .permitAll()
                                                .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
                                                .requestMatchers("/admin/**").hasRole("ADMIN")
                                                .anyRequest().authenticated())
                                .formLogin((form) -> form
                                                .loginPage("/signin")
                                                .loginProcessingUrl("/login")
                                                .defaultSuccessUrl("/", true)
                                                .failureUrl("/signin?error")
                                                .permitAll())
                                .logout((logout) -> logout
                                                .logoutUrl("/logout")
                                                .logoutSuccessUrl("/")
                                                .permitAll());

                return http.build();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder(); // TODO: Use NoOpPasswordEncoder for now if passwords are plain
                                                    // text, but
                                                    // BCrypt is better
        }

        @Bean
        public UserDetailsService userDetailsService() {
                return username -> userRepository.findByName(username)
                                .map(user -> org.springframework.security.core.userdetails.User.builder()
                                                .username(user.getName())
                                                .password(user.getPassword())
                                                .roles(user.getRole())
                                                .build())
                                .orElseThrow(() -> new UsernameNotFoundException("User Not Found"));
        }

}