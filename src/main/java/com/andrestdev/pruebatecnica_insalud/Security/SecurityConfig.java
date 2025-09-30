package com.andrestdev.pruebatecnica_insalud.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final UsuarioServiceSecurity usuarioService;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(UsuarioServiceSecurity usuarioService, JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.usuarioService = usuarioService;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()

                        // ✅ SOLO ADMIN - Gestión de entidades maestras
                        .requestMatchers("/api/empleado/**").hasRole("ADMIN")
                        .requestMatchers("/api/especialidad/**").hasRole("ADMIN")
                        .requestMatchers("/api/paciente/**").hasRole("ADMIN")
                        .requestMatchers("/api/persona/**").hasRole("ADMIN")

                        // ✅ PACIENTE - Solo puede VER sus atenciones
                        .requestMatchers(HttpMethod.GET, "/api/atenciones/mias").hasRole("PACIENTE")

                        // ✅ ADMIN - Ver todas las atenciones
                        .requestMatchers(HttpMethod.GET, "/api/atenciones").hasRole("ADMIN")

                        // ✅ ADMIN y MEDICO - Crear y modificar atenciones
                        .requestMatchers(HttpMethod.POST, "/api/atenciones").hasAnyRole("ADMIN", "MEDICO")
                        .requestMatchers(HttpMethod.PUT, "/api/atenciones/**").hasAnyRole("ADMIN", "MEDICO")

                        // ✅ SOLO ADMIN - Eliminar atenciones
                        .requestMatchers(HttpMethod.DELETE, "/api/atenciones/**").hasRole("ADMIN")

                        // ✅ CUALQUIER OTRO endpoint de atenciones (como GET por ID, etc.)
                        .requestMatchers("/api/atenciones/**").authenticated()


                        .anyRequest().denyAll()
                )
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(usuarioService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}