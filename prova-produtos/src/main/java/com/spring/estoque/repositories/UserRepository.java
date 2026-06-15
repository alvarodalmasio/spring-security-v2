package com.spring.estoque.repositories;

import com.spring.estoque.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

/*
 * Repository responsavel por acessar os dados
 * da entidade User no banco de dados.
 *
 * JpaRepository ja fornece metodos prontos como:
 * - save()
 * - findAll()
 * - findById()
 * - delete()
 *
 * Nao e necessario escrever SQL manualmente
 * para operacoes basicas.
 */

public interface UserRepository extends JpaRepository<User, Long> {

    /*
     * Metodo responsavel por buscar um usuario
     * atraves do login.
     *
     * O Spring Data JPA cria a consulta automaticamente
     * baseado no nome do metodo.
     *
     * Exemplo gerado:
     * SELECT * FROM users WHERE login = ?
     *
     * Retorna um UserDetails,
     * utilizado pelo Spring Security
     * no processo de autenticacao.
     */

    UserDetails findByLogin(String login);
}
