package com.spring.estoque.controllers;

import com.spring.estoque.models.Produto;
import com.spring.estoque.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    /*
     * Criar Produto (POST /api/produtos)
     * Resposta: 201 Created com o produto criado.
     */
    @PostMapping
    public ResponseEntity<Produto> criarProduto(@RequestBody Produto produto){
        Produto produtoCriado = produtoService.criarProduto(produto);
        URI location = URI.create("/api/produtos/" + produtoCriado.getId());
        return ResponseEntity.created(location).body(produtoCriado);
    }

    /*
     * Listar Todos os Produtos (GET /api/produtos)
     * Resposta: 200 OK com a lista de produtos.
     */
    @GetMapping
    public ResponseEntity<List<Produto>> listarProdutos(){
        return ResponseEntity.ok(produtoService.findAll());
    }

    /*
     * Buscar Produto por ID (GET /api/produtos/{id})
     * Resposta: 200 OK ou 404 Not Found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id){
        return produtoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /*
     * Atualizar Produto (PUT /api/produtos/{id})
     * Resposta: 200 OK ou 404 Not Found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizarProduto(@PathVariable Long id, @RequestBody Produto produto){
        return produtoService.atualizarProduto(id, produto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /*
     * Deletar Produto (DELETE /api/produtos/{id})
     * Resposta: 204 No Content ou 404 Not Found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
        if(produtoService.deletarProduto(id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
