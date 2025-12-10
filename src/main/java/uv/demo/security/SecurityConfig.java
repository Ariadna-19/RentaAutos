/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import uv.demo.models.Usuario;
import uv.demo.repositories.UsuarioRepository;

/**
 *
 * @author ariadna
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable())   // ⬅️ AGREGAR ESTO

        .authorizeHttpRequests((requests) -> requests
            .requestMatchers("/login", "/css/**", "/js/**", "/images/**").permitAll()
            .requestMatchers("/usuarios/**").hasRole("ADMIN")
            .anyRequest().authenticated()
        )
        .formLogin((form) -> form
            .loginPage("/login")
            .defaultSuccessUrl("/vehiculos", true)
            .permitAll()
        )
        .logout((logout) -> logout
            .logoutSuccessUrl("/login?logout")
            .permitAll()
        );

    return http.build();
}


    @Bean
    public UserDetailsService userDetailsService(UsuarioRepository usuarioRepo) {
        return username -> {
            Usuario user = usuarioRepo.findByNombreUsuario(username);
            if (user == null) {
                throw new UsernameNotFoundException("Usuario no encontrado");
            }
            return User.withUsername(user.getNombreUsuario())
                    .password(user.getContrasena()) 
                    // Spring Security agregará automáticamente el prefijo ROLE_ internamente
                    // Si en tu BD dice 'ADMIN', aquí funcionará con hasRole("ADMIN")
                    .roles(user.getRol().getNombre()) 
                    .build();
        };
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}