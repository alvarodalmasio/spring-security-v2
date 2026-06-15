package com.spring.estoque.enums;

/*
 * Enum responsavel por representar o status de um produto no estoque.
 *
 * ENUM:
 * E um tipo especial usado para armazenar valores fixos e constantes.
 *
 * Valores possiveis:
 *
 * DISPONIVEL
 * - produto disponivel para venda
 *
 * ESGOTADO
 * - produto sem unidades em estoque
 *
 * INATIVO
 * - produto desativado / fora de linha
 */

public enum StatusProduto {

    // Produto disponivel para venda
    DISPONIVEL,

    // Produto sem unidades em estoque
    ESGOTADO,

    // Produto desativado / fora de linha
    INATIVO;
}
