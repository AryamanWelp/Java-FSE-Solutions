package com.cognizant.springlearn.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Hands-on 10: Spring Security Configuration.
 *
 * Spring Boot 3 / Spring Security 6 uses SecurityFilterChain beans
 * instead of extending WebSecurityConfigurerAdapter (which was removed).
 *
 * Security rules:
 *   - /hello           → permitAll (no authentication required)
 *   - /authenticate    → requires Basic Auth with USER or ADMIN role
 *   - all other URLs   → requires valid JWT Bearer token
 *
 * In-memory users:
 *   - user/pwd  → ROLE_USER
 *   - admin/pwd → ROLE_ADMIN
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(SecurityConfig.class);

    /**
     * In-memory user store with two users for testing.
     * withDefaultPasswordEncoder() is deprecated but functional — acceptable for exercises.
     */
    @Bean
    @SuppressWarnings("deprecation")
    public InMemoryUserDetailsManager userDetailsService() {
        LOGGER.info("Configuring in-memory users");

        UserDetails user = User.withDefaultPasswordEncoder()
                .username("user")
                .password("pwd")
                .roles("USER")
                .build();

        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("pwd")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    /**
     * Exposes the AuthenticationManager bean so it can be injected
     * into SecurityFilterChain and JwtAuthorizationFilter.
     */
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * Main security filter chain configuration.
     *
     * Spring Boot 3 equivalent of the old configure(HttpSecurity) method:
     *   - .csrf(csrf -> csrf.disable())             replaces .csrf().disable()
     *   - .httpBasic(Customizer.withDefaults())      replaces .httpBasic()
     *   - .requestMatchers(...)                      replaces .antMatchers(...)
     *   - .addFilter(...)                            remains the same
     *
     * The JwtAuthorizationFilter intercepts all requests and validates
     * the Bearer token in the Authorization header.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           AuthenticationManager authenticationManager) throws Exception {
        LOGGER.info("Configuring security filter chain");

        http
            .csrf(csrf -> csrf.disable())
            .httpBasic(Customizer.withDefaults())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/hello").permitAll()
                .requestMatchers("/authenticate").hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated()
            )
            .addFilter(new JwtAuthorizationFilter(authenticationManager));

        return http.build();
    }
}
