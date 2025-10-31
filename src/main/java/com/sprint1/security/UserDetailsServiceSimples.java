package com.sprint1.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

/**
 * Implementação do UserDetailsService que simula um usuário fixo para o projeto.
 * Em um ambiente de produção, esta classe faria a busca em um banco de dados real.
 */
@Service
public class UserDetailsServiceSimples implements UserDetailsService {

    // Senha codificada para o usuário 'admin'
    // A senha original (não codificada) é "admin123"
    private final String ENCODED_PASSWORD;
    private static final String USERNAME = "admin";

    public UserDetailsServiceSimples(PasswordEncoder passwordEncoder) {
        // Codifica a senha simples no momento da inicialização
        this.ENCODED_PASSWORD = passwordEncoder.encode("admin123");
    }

    /**
     * Carrega o usuário pelo nome de usuário.
     * @param username o nome de usuário (esperamos "admin")
     * @return UserDetails contendo credenciais e autorizações
     * @throws UsernameNotFoundException se o nome de usuário não for "admin"
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (USERNAME.equals(username)) {
            // Cria um objeto UserDetails com o nome de usuário, a senha codificada
            // e uma lista vazia de authorities (não precisamos de roles neste projeto)
            return new User(
                    USERNAME,
                    ENCODED_PASSWORD,
                    Collections.emptyList()
            );
        } else {
            throw new UsernameNotFoundException("Usuário não encontrado: " + username);
        }
    }
}
