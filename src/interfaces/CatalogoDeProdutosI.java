package interfaces;

import entity.Produto;

import java.util.List;
import java.util.Optional;

public interface CatalogoDeProdutosI {
    List<Produto> listarProdutos();
    Optional<Produto> getProduto(Long id);
}