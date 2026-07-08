package com.example.TravelMate.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import com.example.TravelMate.service.CustomUserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.http.HttpMethod;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(JwtFilter jwtFilter,
            CustomUserDetailsService userDetailsService) {
        this.jwtFilter = jwtFilter;
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        return http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // Public APIs and Static Frontend Resources
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/login.html",
                                "/register.html",
                                "/admin.html",
                                "/guide.html",
                                "/traveler.html",
                                "/*.css",
                                "/*.js",
                                "/*.ico",
                                "/*.png",
                                "/*.jpg",
                                "/users/generate-token",
                                "/users/health",
                                "/auth/**",
                                "/swagger-ui/**",
                                "/v3/api-docs/**")
                        .permitAll()

                        // Restrict Traveler Entities
                        .requestMatchers("/users/**", "/expenses/**", "/trips/**", "/itineraries/**").hasAnyRole("TRAVELER", "ADMIN")

                        // Restrict Guide Entities (Write Operations)
                        .requestMatchers(HttpMethod.POST, "/destinations/**", "/routes/**", "/travel-packages/**", "/addGuide").hasAnyRole("GUIDE", "ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/destinations/**", "/routes/**", "/travel-packages/**", "/updateGuide/**").hasAnyRole("GUIDE", "ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/destinations/**", "/routes/**", "/travel-packages/**", "/deleteGuide/**").hasAnyRole("GUIDE", "ADMIN")

                        // Restrict Guide Entities (Read Operations)
                        .requestMatchers(HttpMethod.GET, "/destinations/**", "/travel-packages/**").hasAnyRole("TRAVELER", "GUIDE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/routes/**", "/fetchAllGuides", "/guide/**").hasAnyRole("GUIDE", "ADMIN")

                        // All other APIs need authentication
                        .anyRequest().authenticated())

                // Stateless session for JWT
                .sessionManagement(session -> session.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS))

                // Authentication provider
                .authenticationProvider(authenticationProvider())

                // JWT Filter
                .addFilterBefore(jwtFilter,
                        UsernamePasswordAuthenticationFilter.class)

                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);

        authProvider.setPasswordEncoder(passwordEncoder());

        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {

        return config.getAuthenticationManager();
    }

    @Bean
    public org.springframework.web.cors.CorsConfigurationSource corsConfigurationSource() {
        org.springframework.web.cors.CorsConfiguration configuration = new org.springframework.web.cors.CorsConfiguration();
        configuration.addAllowedOriginPattern("*");
        configuration.addAllowedMethod("*");
        configuration.addAllowedHeader("*");
        configuration.setAllowCredentials(true);
        org.springframework.web.cors.UrlBasedCorsConfigurationSource source = new org.springframework.web.cors.UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
