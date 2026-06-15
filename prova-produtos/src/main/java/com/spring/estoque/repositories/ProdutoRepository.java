package com.spring.estoque.repositories;

import com.spring.estoque.models.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
 * Repository responsavel por acessar os dados
 * da entidade Produto no banco de dados.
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

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
