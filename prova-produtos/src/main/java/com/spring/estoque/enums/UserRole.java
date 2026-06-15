package com.spring.estoque.enums;

/*
 * Enum responsavel por representar os tipos de perfil
 * (roles/permissoes) dos usuarios do sistema.
 *
 * ENUM:
 * E um tipo especial usado para armazenar valores fixos
 * e constantes.
 *
 * Nesse sistema existem dois perfis:
 *
 * ADMIN
 * - possui permissoes administrativas
 * - pode acessar rotas restritas
 *
 * USER
 * - usuario comum do sistema
 * - possui acesso limitado
 *
 * O Spring Security utiliza essas roles
 * para controlar permissoes das rotas.
 *
 * Exemplo:
 * .hasRole("ADMIN")
 *
 * Isso significa que apenas usuarios
 * com perfil ADMIN poderao acessar a rota.
 */

public enum UserRole {

    // Perfil administrador
    ADMIN,

    // Perfil usuario comum
    USER;
}
