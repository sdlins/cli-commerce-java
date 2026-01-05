package adapter;

import entity.Produto;
import externo.CatalogoFake;
import interfaces.CatalogoDeProdutosI;

import java.util.List;

public class CatalogoFakeAdapter implements CatalogoDeProdutosI {
    CatalogoFake catalogo;

    public CatalogoFakeAdapter () {
        this.catalogo = new CatalogoFake();
    }

    @Override
    public List<Produto> listarProdutos() {
        return List.of();
    }

    @Override
    public Produto getProduto(Long id) {
        return null;
    }
}
