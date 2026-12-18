package io.github.aureon.aureonprodutos.service;

import io.github.aureon.aureonprodutos.model.Produto;
import io.github.aureon.aureonprodutos.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public Produto salvar(Produto produto){
        return produtoRepository.save(produto);
    }

    public Optional<Produto> obterPorCodigo(Long codigo){
        return produtoRepository.findById(codigo);
    }
}
