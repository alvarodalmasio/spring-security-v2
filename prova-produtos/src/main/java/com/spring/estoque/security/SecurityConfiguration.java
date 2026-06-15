package com.spring.estoque.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        /*
         * Metodo responsavel por configurar a seguranca da aplicacao.
         *
         * Aqui definimos:
         * - quais rotas podem ser acessadas sem login
         * - quais precisam de autenticacao
         * - quais exigem permissoes especificas
         * - como sera o gerenciamento de sessao
         */

        return httpSecurity

                /*
                 * Desabilita a protecao CSRF.
                 *
                 * Em APIs REST normalmente o CSRF e desativado,
                 * pois a autenticacao acontece por token/credenciais.
                 */
                .csrf(csrf -> csrf.disable())

                /*
                 * Permite que o console web do H2 seja exibido
                 * dentro de um frame (necessario para o /h2-console).
                 */
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))

                /*
                 * Define que a aplicacao sera STATELESS.
                 *
                 * Isso significa:
                 * - o servidor nao guarda sessao do usuario
                 * - cada requisicao precisa enviar as credenciais novamente
                 */
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                /*
                 * Configuracao das permissoes das rotas.
                 */
                .authorizeHttpRequests(authorize -> authorize

                        /*
                         * Permite login e cadastro de usuario sem autenticacao.
                         */
                        .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/auth/register").permitAll()

                        /*
                         * Libera o console do H2 (apenas para estudo).
                         */
                        .requestMatchers(AntPathRequestMatcher.antMatcher("/h2-console/**")).permitAll()

                        /*
                         * Apenas usuarios ADMIN podem criar, atualizar e deletar produtos.
                         */
                        .requestMatchers(HttpMethod.POST, "/api/produtos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/produtos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/produtos/**").hasRole("ADMIN")

                        /*
                         * Leitura de produtos: qualquer usuario autenticado (ADMIN ou USER).
                         */
                        .requestMatchers(HttpMethod.GET, "/api/produtos/**").hasAnyRole("ADMIN", "USER")

                        /*
                         * Qualquer outra rota exige autenticacao.
                         */
                        .anyRequest().authenticated()
                )

                /*
                 * Habilita a autenticacao HTTP Basic (usuario e senha).
                 *
                 * E o mecanismo que valida as credenciais enviadas
                 * em cada requisicao (ex: curl -u admin:123456),
                 * usando o UserDetailsService e o PasswordEncoder.
                 */
                .httpBasic(Customizer.withDefaults())

                /*
                 * Finaliza a configuracao da seguranca
                 * e cria o filtro de seguranca da aplicacao.
                 */
                .build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration) throws Exception {

        /*
         * Bean responsavel por fornecer o AuthenticationManager.
         *
         * O AuthenticationManager e o componente do Spring Security
         * responsavel por realizar o processo de autenticacao.
         *
         * Ele verifica:
         * - usuario
         * - senha
         * - permissoes
         */

        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){

        /*
         * Bean responsavel por criptografar senhas.
         *
         * BCryptPasswordEncoder utiliza o algoritmo BCrypt,
         * um dos mais seguros para armazenamento de senhas.
         *
         * A senha NAO fica salva em texto puro no banco.
         *
         * Tambem e utilizado para comparar a senha digitada
         * com a senha criptografada armazenada no banco.
         */

        return new BCryptPasswordEncoder();
    }

}
