package com.spring.estoque.models;

import com.spring.estoque.enums.StatusProduto;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

/*
 * Classe que representa a entidade Produto no banco de dados.
 *
 * A anotacao @Entity informa ao JPA/Hibernate
 * que essa classe sera transformada em uma tabela.
 */

@Entity

/*
 * Define o nome da tabela no banco de dados.
 */
@Table(name = "TBL_PRODUTOS")

/*
 * @Data e uma anotacao do Lombok.
 *
 * Ela gera automaticamente:
 * - getters
 * - setters
 * - toString()
 * - equals()
 * - hashCode()
 */
@Data
public class Produto {

    /*
     * Define o atributo como chave primaria da tabela.
     */
    @Id

    /*
     * Define que o ID sera gerado automaticamente
     * pelo banco de dados.
     *
     * IDENTITY:
     * normalmente usado com AUTO_INCREMENT.
     */
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Nome do produto.
     */
    private String nome;

    /*
     * Descricao detalhada do produto.
     */
    private String descricao;

    /*
     * Preco unitario do produto.
     */
    private BigDecimal preco;

    /*
     * Status atual do produto no estoque.
     *
     * @Enumerated(EnumType.STRING):
     * salva o nome do enum no banco (ex: "DISPONIVEL")
     * em vez de salvar o numero da posicao (0, 1, 2).
     */
    @Enumerated(EnumType.STRING)
    private StatusProduto status;

}
