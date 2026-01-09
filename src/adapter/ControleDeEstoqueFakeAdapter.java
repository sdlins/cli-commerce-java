package adapter;

import externo.estoque.ControleDeEstoqueFake;
import externo.estoque.ItemDeEstoque;
import interfaces.ControleDeEstoqueI;

import java.util.List;
import java.util.Map;

public class ControleDeEstoqueFakeAdapter implements ControleDeEstoqueI {
    public final ControleDeEstoqueFake estoque;

    public ControleDeEstoqueFakeAdapter() {
        this.estoque = new ControleDeEstoqueFake(this.gerarItensNoEstoque());
    }

    @Override
    public boolean possuiEstoque(long id, int quantidade) {
        return this.estoque.possuiEstoque(id, quantidade);
    }

    @Override
    public int quantidadeNoEstoque(long id) {
        return this.estoque.quantidadeNoEstoque(id);
    }

    @Override
    public boolean adicionarAoEstoque(ItemDeEstoque item) {
        return this.estoque.adicionarAoEstoque(item);
    }

    @Override
    public boolean removerDoEstoque(long id) {
        return this.estoque.removerDoEstoque(id);
    }

    @Override
    public boolean reduzirEstoque(long id, int quantidade) {
        return this.estoque.reduzirEstoque(id, quantidade);
    }

    @Override
    public boolean aumentarEstoque(long id, int quantidade) {
        return this.estoque.aumentarEstoque(id, quantidade);
    }

    @Override
    public List<ItemDeEstoque> listarItens() {
        return List.of();
    }

    private Map<Long, ItemDeEstoque> gerarItensNoEstoque() {
        return Map.of(
            1L, new ItemDeEstoque(1L, 10, "Setor X"),
            2L, new ItemDeEstoque(2L, 10, "Setor Y"),
            3L, new ItemDeEstoque(3L, 10, "Setor Z")
        );
    }
}
