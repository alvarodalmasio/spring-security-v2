package com.spring.estoque.models;

/*
 * Record utilizado para receber os dados de autenticacao.
 *
 * O record e uma forma simplificada de criar classes
 * apenas para transporte de dados (DTO).
 *
 * Nesse caso ele representa:
 * - login do usuario
 * - senha do usuario
 *
 * Geralmente e utilizado no endpoint de login.
 *
 * Exemplo JSON recebido:
 * {
 *    "login": "admin",
 *    "password": "123456"
 * }
 *
 * O Java cria automaticamente:
 * - construtor
 * - getters
 * - toString()
 * - equals()
 * - hashCode()
 */

public record AuthenticationDTO(String login, String password) {
}
