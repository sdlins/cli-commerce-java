package externo.carrinho;

import entity.ItemDeVenda;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CarrinhoFake {
    private final Map<Long, LinhaCarrinho> linhas = new HashMap<>();

    public Map<Long, LinhaCarrinho> getLinhas() {
        return Map.copyOf(this.linhas);
    }

    public void adicionarItem(ItemDeVenda item, Integer quantidade) {
        if (item == null) {
            throw new RuntimeException("ItemDeVenda nulo!");
        }

        if (quantidade == 0) {
            return;
        }

        if (quantidade < 0) {
            this.removerItem(item, Math.abs(quantidade));
            return;
        }

        this.linhas.compute(item.id(), (id, linhaAtual) -> {
            if (linhaAtual != null) {
                int novaQuantidade = linhaAtual.quantidade() + quantidade;
                BigDecimal novoValor = linhaAtual.itemDeVenda().preco().multiply(BigDecimal.valueOf(novaQuantidade));
                return new LinhaCarrinho(linhaAtual.itemDeVenda(), novaQuantidade, novoValor);
            }

            return new LinhaCarrinho(item, quantidade, item.preco().multiply(BigDecimal.valueOf(quantidade)));
        });
    }

    public void removerItem(ItemDeVenda item, Integer quantidade) {
        this.linhas.compute(item.id(), (id, linhaAtual) -> {
            if (linhaAtual == null) {
                return null;
            }

            int novaQuantidade = linhaAtual.quantidade() - quantidade;
            if (novaQuantidade < 1) {
                return null;
            }

            BigDecimal novoPreco = item.preco().multiply(BigDecimal.valueOf(novaQuantidade));
            return new LinhaCarrinho(item, novaQuantidade, novoPreco);
        });
    }

    public Integer quantidadeTotal() {
        return this.linhas.values().stream()
                .mapToInt(LinhaCarrinho::quantidade)
                .sum();
    }

    public BigDecimal valorTotal() {
        return this.linhas.values().stream()
                .map(LinhaCarrinho::valor)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


}