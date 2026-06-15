package com.spring.estoque.services;

import com.spring.estoque.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

   @Autowired
   private UserRepository userRepository;

    /**
     * Metodo responsavel por buscar um usuario no banco de dados
     * atraves do login informado.
     *
     * O Spring Security chama automaticamente esse metodo
     * durante o processo de autenticacao.
     *
     * @param username -> login digitado pelo usuario
     * @return UserDetails -> objeto contendo os dados do usuario
     *         (login, senha e permissoes)
     * @throws UsernameNotFoundException -> excecao lancada
     *         caso o usuario nao seja encontrado
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByLogin(username);
    }
}
