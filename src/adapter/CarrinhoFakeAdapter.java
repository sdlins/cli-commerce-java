package adapter;

import entity.ItemDeVenda;
import externo.carrinho.CarrinhoFake;
import externo.carrinho.LinhaCarrinho;
import interfaces.CarrinhoDeComprasI;

import java.math.BigDecimal;
import java.util.Map;

public class CarrinhoFakeAdapter implements CarrinhoDeComprasI {
    CarrinhoFake carrinho;

    public CarrinhoFakeAdapter() {
        this.carrinho = new CarrinhoFake();
    }

    @Override
    public void adicionarItem(ItemDeVenda item, Integer quantidade) {
        this.carrinho.adicionarItem(item, quantidade);
    }

    @Override
    public void removerItem(ItemDeVenda item, Integer quantidade) {
        this.carrinho.removerItem(item, quantidade);
    }

    @Override
    public Map<Long, LinhaCarrinho> listarItens() {
        return this.carrinho.getLinhas();
    }

    @Override
    public Integer quantidadeDoItem(Long id) {
        LinhaCarrinho linhaCarrinho = this.carrinho.getLinhas().get(id);
        if (linhaCarrinho == null) {
            return 0;
        }
        return linhaCarrinho.quantidade();
    }

    @Override
    public Integer quantidadeTotal() {
        return this.carrinho.quantidadeTotal();
    }

    @Override
    public BigDecimal valorTotal() {
        return this.carrinho.valorTotal();
    }
}