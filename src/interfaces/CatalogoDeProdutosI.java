package interfaces;

import entity.Produto;

import java.util.List;

public interface CatalogoDeProdutosI {
    List<Produto> listarProdutos();
    Produto getProduto(Long id);
}
