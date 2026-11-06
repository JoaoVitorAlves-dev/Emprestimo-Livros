package com.alves.emprestimolivro.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final TokenFilter tokenFilter;

    public SecurityConfig(TokenFilter tokenFilter) {
        this.tokenFilter = tokenFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        http.csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(HttpMethod.POST, "/usuario/auth/refresh", "/usuario/auth/register", "/usuario/auth/login").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/usuario/auth/delete").authenticated()

                        .requestMatchers(HttpMethod.GET, "/emprestimo/find").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/emprestimo/create").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/emprestimo/update/{id}").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/emprestimo/delete/{id}").authenticated()

                        .requestMatchers(HttpMethod.GET,"/livro/find").permitAll()
                        .requestMatchers(HttpMethod.POST, "/livro/create").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/livro/update/{id}").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/livro/delete/{id}").hasRole("ADMIN")

                        .anyRequest().authenticated()
                )
                .addFilterBefore(tokenFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) {
        return configuration.getAuthenticationManager();
    }

}
