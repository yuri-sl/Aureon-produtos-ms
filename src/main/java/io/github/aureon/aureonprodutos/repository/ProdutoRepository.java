package io.github.aureon.aureonprodutos.repository;

import io.github.aureon.aureonprodutos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto,Long> {
}
