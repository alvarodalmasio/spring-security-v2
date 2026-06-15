package com.spring.estoque.models;

import com.spring.estoque.enums.UserRole;

/*
 * Record utilizado para receber os dados de cadastro de usuario.
 *
 * Representa:
 * - login do usuario
 * - senha do usuario
 * - perfil (role) do usuario: ADMIN ou USER
 */

public record RegisterDTO(String login, String password, UserRole role) {
}
