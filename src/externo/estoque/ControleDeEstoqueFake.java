package externo.estoque;

import interfaces.ControleDeEstoqueI;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class ControleDeEstoqueFake implements ControleDeEstoqueI {
    private final Map<Long, ItemDeEstoque> itensNoEstoque;

    public ControleDeEstoqueFake(Map<Long, ItemDeEstoque> itensNoEstoque) {
        this.itensNoEstoque = itensNoEstoque;
    }

    @Override
    public boolean possuiEstoque(long id, int quantidade) {
        ItemDeEstoque itemDeEstoque = this.itensNoEstoque.get(id);
        if (itemDeEstoque == null) {
            return false;
        }
        return itemDeEstoque.quantidade() >= quantidade;
    }

    @Override
    public int quantidadeNoEstoque(long id) {
        return this.itensNoEstoque.get(id).quantidade();
    }

    @Override
    public boolean adicionarAoEstoque(ItemDeEstoque item) {
        if (item == null) {
            return false;
        }

        this.itensNoEstoque.merge(item.id(), item, (itemAtual, itemNovo) -> {
            return new ItemDeEstoque(itemAtual.id(), itemAtual.quantidade() + itemNovo.quantidade(), itemAtual.localizacao());
        });

        return true;
    }

    @Override
    public boolean removerDoEstoque(long id) {
        return this.itensNoEstoque.remove(id) != null;
    }

    @Override
    public boolean reduzirEstoque(long id, int quantidade) {
        return this.alterarQuantidadeEstoque(id, Math.abs(quantidade) * -1);
    }

    @Override
    public boolean aumentarEstoque(long id, int quantidade) {
        return this.alterarQuantidadeEstoque(id, Math.abs(quantidade));
    }

    private boolean alterarQuantidadeEstoque(Long id, int quantidade) {
        AtomicBoolean alterou = new AtomicBoolean(false);

        // ItemDeEstoque itemDeEstoque = this.itensNoEstoque.get(id);
        this.itensNoEstoque.compute(id, (idItem, itemDeEstoque) -> {
            if (itemDeEstoque == null) {
                return null;
            }

            alterou.set(true);
            int novaQuantidade = itemDeEstoque.quantidade() + quantidade;
            if (novaQuantidade < 0) {
                novaQuantidade = 0;
            }

            return new ItemDeEstoque(itemDeEstoque.id(), novaQuantidade, itemDeEstoque.localizacao());
        });

        return alterou.get();
    }

    @Override
    public List<ItemDeEstoque> listarItens() {
        return List.copyOf(this.itensNoEstoque.values());
    }
}