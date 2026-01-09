package interfaces;

import entity.ItemDeVenda;
import externo.carrinho.LinhaCarrinho;

import java.math.BigDecimal;
import java.util.Map;

public interface CarrinhoDeComprasI {
    void adicionarItem(ItemDeVenda item, Integer quantidade);
    void removerItem(ItemDeVenda item, Integer quantidade);
    Map<Long, LinhaCarrinho> listarItens();
    Integer quantidadeDoItem(Long id);
    Integer quantidadeTotal();
    BigDecimal valorTotal();
}