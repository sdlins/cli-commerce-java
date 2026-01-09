package adapter;

import entity.Produto;
import externo.catalogo.Catalogo;
import interfaces.CatalogoDeProdutosI;

import java.util.List;
import java.util.Optional;

public class CatalogoAlexandreAdapter implements CatalogoDeProdutosI {
    Catalogo catalogo;

    public CatalogoAlexandreAdapter() {
        this.catalogo = new Catalogo();
    }

    @Override
    public List<Produto> listarProdutos() {
        // Conversão ainda inútil, já que está convertendo de produto pra produto, mas visando facilitar a troca quando chegar o Objeto real;
        return this.catalogo.listarProdutos().stream()
                .map(p -> new Produto(p.id(), p.nome(), p.descricao(), p.peso(), p.largura(), p.altura(), p.profundidade(), p.preco()))
                .toList();
    }

    @Override
    public Optional<Produto> getProduto(Long id) {
        Produto p;
        try {
            p = this.catalogo.getProduto(id);
        } catch (Exception e) {
            return Optional.empty();
        }
        return Optional.ofNullable(p);
    }
}
