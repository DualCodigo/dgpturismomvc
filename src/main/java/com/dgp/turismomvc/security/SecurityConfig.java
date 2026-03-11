package com.dgp.turismomvc.security;

import com.dgp.turismomvc.config.AdminCredentialsProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Seguridad: público (/, /distritos/**, /login) y admin (/admin/**).
 */
@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(AdminCredentialsProperties adminProps, PasswordEncoder encoder) {
        var admin = User.withUsername(adminProps.username())
                .password(encoder.encode(adminProps.password()))
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(admin);
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
          .authorizeHttpRequests(auth -> auth
              .requestMatchers("/", "/login", "/distritos/**").permitAll()
              .requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()
              .requestMatchers("/error/**").permitAll()
              .requestMatchers("/admin/**").hasRole("ADMIN")
              .anyRequest().permitAll()
          )
          .formLogin(form -> form
              .loginPage("/login")
              .permitAll()
              .defaultSuccessUrl("/admin", true)
          )
          .logout(logout -> logout
              .logoutUrl("/logout")
              .logoutSuccessUrl("/")
              .permitAll()
          )
          .csrf(Customizer.withDefaults());

        return http.build();
    }
}
