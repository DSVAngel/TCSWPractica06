package org.uv.TCSWPractica06.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf().disable() // ✅ Desactiva CSRF para permitir POST/PUT/DELETE desde Postman
            .authorizeRequests()
                .antMatchers("/**").permitAll() // ✅ Permite TODOS los endpoints
                .anyRequest().permitAll()
            .and()
            .formLogin().disable()
            .httpBasic().disable();

        return http.build();
    }
}
