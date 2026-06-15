package com.spring.estoque.services;

import com.spring.estoque.models.Produto;
import com.spring.estoque.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Classe responsavel pelas regras de negocio
 * relacionadas a entidade Produto.
 *
 * A anotacao @Service indica que essa classe
 * pertence a camada de servico da aplicacao.
 */

@Service
public class ProdutoService {

    /*
     * Injeta automaticamente o repository do Produto.
     */
    @Autowired
    private ProdutoRepository produtoRepository;

    /*
     * Lista todos os produtos cadastrados no banco.
     */
    public List<Produto> findAll(){
        return produtoRepository.findAll();
    }

    /*
     * Busca um produto pelo seu ID.
     *
     * Retorna um Optional:
     * - presente -> produto encontrado
     * - vazio   -> produto nao encontrado
     */
    public Optional<Produto> findById(Long id){
        return produtoRepository.findById(id);
    }

    /*
     * Cadastra um novo produto.
     *
     * save():
     * - se o ID estiver vazio -> cria um novo registro
     * - se o ID existir       -> atualiza o registro
     */
    public Produto criarProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    /*
     * Atualiza um produto existente.
     *
     * Se o produto nao existir, retorna Optional vazio
     * para que o controller responda 404.
     */
    public Optional<Produto> atualizarProduto(Long id, Produto produtoAtualizado){
        return produtoRepository.findById(id).map(produto -> {
            produto.setNome(produtoAtualizado.getNome());
            produto.setDescricao(produtoAtualizado.getDescricao());
            produto.setPreco(produtoAtualizado.getPreco());
            produto.setStatus(produtoAtualizado.getStatus());
            return produtoRepository.save(produto);
        });
    }

    /*
     * Deleta um produto pelo ID.
     *
     * Retorna:
     * - true  -> produto existia e foi excluido
     * - false -> produto nao encontrado (controller responde 404)
     */
    public boolean deletarProduto(Long id){
        if(produtoRepository.existsById(id)){
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
