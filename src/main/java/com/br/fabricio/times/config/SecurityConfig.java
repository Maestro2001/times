package com.br.fabricio.times.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // 🛑 CORREÇÃO: Injeção de Dependência via Construtor (Prática recomendada)
    private final MyUserDetailsService userDetailsService;

    // Construtor para injeção automática (sem a necessidade do @Autowired no campo)
    public SecurityConfig(MyUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    // 1. Define o enconder de senha (BCrypt) [cite: 2655]
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 2. Define as regras de filtro (A Cadeia de Filtros)
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .userDetailsService(userDetailsService) // Usa o serviço injetado
                .authorizeHttpRequests(auth -> auth
                        // Libera acesso público (Home, Login, Estáticos)
                        .requestMatchers("/", "/login", "/css/**", "/js/**", "/img/**").permitAll()

                        // Regra de Autorização: Apenas ADMIN pode acessar o CRUD de Times e Jogadores
                        .requestMatchers("/times/**", "/jogadores/create", "/jogadores/*/edit", "/jogadores/*/delete").hasRole("ADMIN")

                        // Outras páginas de listagem e visualização podem ser acessadas por qualquer usuário logado
                        .requestMatchers("/jogadores/**").authenticated()

                        // Qualquer outra requisição deve ser autenticada
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form // Configurações do formulário de login [cite: 2639]
                        .loginPage("/login")
                        .defaultSuccessUrl("/index", true) // Redireciona para a Home em caso de sucesso
                        .failureUrl("/login?error=true") // Redireciona em caso de falha [cite: 2646]
                        .permitAll()
                )
                .logout(logout -> logout // Configurações de logout [cite: 2647]
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true") // Redireciona após sair [cite: 2649]
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )
                .exceptionHandling(ex -> ex.accessDeniedHandler(accessDeniedHandler()));

        return http.build();
    }

    // 3. Handler para Acesso Negado (Acesso Denied) [cite: 2819]
    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return (request, response, accessDeniedException) -> {
            response.sendRedirect(request.getContextPath() + "/access-denied?from=" + request.getRequestURI());
        };
    }
}