package com.hotelbooking.config;

import com.hotelbooking.repository.UserRepository;
import com.hotelbooking.security.AccountStatusValidationFilter;
import com.hotelbooking.service.CustomUserDetailsService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.SecurityContextHolderFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            CustomUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            DaoAuthenticationProvider authenticationProvider,
            UserRepository userRepository)
            throws Exception {

        http
            .authenticationProvider(authenticationProvider)

            .addFilterAfter(
                new AccountStatusValidationFilter(userRepository),
                SecurityContextHolderFilter.class
            )

            .authorizeHttpRequests(authorize -> authorize

                .requestMatchers(
                    "/login",
                    "/register",
                    "/error",
                    "/access-denied",
                    "/css/**",
                    "/js/**",
                    "/images/**",
                    "/webjars/**"
                ).permitAll()

                .requestMatchers(
                    "/admin/users",
                    "/admin/users/**"
                ).hasRole("ADMIN")

                .requestMatchers(
                    HttpMethod.POST,
                    "/customers"
                ).hasAnyRole("MANAGER", "ADMIN")

                .requestMatchers(
                    "/customers/new",
                    "/customers/*/edit",
                    "/customers/*/delete"
                ).hasAnyRole("MANAGER", "ADMIN")

                .requestMatchers(
                    HttpMethod.POST,
                    "/rooms"
                ).hasAnyRole("MANAGER", "ADMIN")

                .requestMatchers(
                    "/rooms/new",
                    "/rooms/*/edit"
                ).hasAnyRole("MANAGER", "ADMIN")

                .requestMatchers(
                    "/bookings/*/edit",
                    "/bookings/*/confirm",
                    "/bookings/*/check-in",
                    "/bookings/*/check-out"
                ).hasAnyRole("MANAGER", "ADMIN")

                .requestMatchers(
                    "/payments/*/refund",
                    "/payments/*/status"
                ).hasAnyRole("MANAGER", "ADMIN")

                .anyRequest().authenticated()
            )

            .exceptionHandling(exception -> exception
                .accessDeniedPage("/access-denied")
            )

            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .usernameParameter("email")
                .passwordParameter("password")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error")
                .permitAll()
            )

            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
}