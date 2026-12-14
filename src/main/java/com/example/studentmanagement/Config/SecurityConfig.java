package com.example.studentmanagement.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.http.HttpMethod;



@Configuration
public class SecurityConfig
{

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter)
    {
        this.jwtAuthenticationFilter=jwtAuthenticationFilter;
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
    {
        http

            .csrf(AbstractHttpConfigurer::disable)

            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            )

            .authorizeHttpRequests(auth ->
                auth
                    .requestMatchers("/api/login").permitAll()
                    .requestMatchers("/api/user/**")
                    .hasAuthority("ADMIN")

                    .requestMatchers(HttpMethod.GET, "/api/student/**")
                    .hasAnyAuthority("ADMIN", "STUDENT")
                    .requestMatchers(HttpMethod.GET, "/api/course/**")
                    .hasAnyAuthority("ADMIN", "STUDENT")

                    .requestMatchers(HttpMethod.POST, "/api/student/**")
                    .hasAuthority("ADMIN")
                    .requestMatchers(HttpMethod.POST, "/api/course/**")
                    .hasAuthority("ADMIN")

                    .requestMatchers(HttpMethod.PUT, "/api/student/**")
                    .hasAuthority("ADMIN")
                    .requestMatchers(HttpMethod.PUT, "/api/course/**")
                    .hasAuthority("ADMIN")

                    .requestMatchers(HttpMethod.DELETE, "/api/student/**")
                    .hasAuthority("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, "/api/course/**")
                    .hasAuthority("ADMIN")


                    .anyRequest().authenticated()
            );

        return http.build();
    }
}
