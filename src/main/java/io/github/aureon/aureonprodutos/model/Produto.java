package io.github.aureon.aureonprodutos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "produtos")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(name = "nome",nullable = false, length = 100)
    private String nome;

    @Column(name = "valor_unitario",nullable = false, precision = 16, scale = 2)
    private BigDecimal valorUnitario;


}
