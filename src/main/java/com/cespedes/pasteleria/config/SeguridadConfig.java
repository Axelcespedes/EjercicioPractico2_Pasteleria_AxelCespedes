package com.cespedes.pasteleria.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SeguridadConfig {

    @Bean
    public PasswordEncoder codificadorClaves() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filtroSeguridad(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(reglas -> reglas
                .requestMatchers("/", "/postres/catalogo", "/consultas/postres",
                        "/registro/**", "/login", "/acceso-denegado", "/error").permitAll()
                .requestMatchers("/carrito/**", "/pedidos/mis-pedidos").hasRole("CLIENTE")
                .requestMatchers("/postres/**", "/categorias/**", "/usuarios/**",
                        "/consultas/reporte").hasRole("ADMIN")
                .anyRequest().authenticated())
            .formLogin(formulario -> formulario
                .loginPage("/login")
                .defaultSuccessUrl("/consultas/postres", true)
                .permitAll())
            .logout(salida -> salida.logoutSuccessUrl("/login?salida").permitAll())
            .exceptionHandling(errores -> errores.accessDeniedPage("/acceso-denegado"));
        return http.build();
    }
}
