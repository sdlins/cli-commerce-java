package interfaces;

import entity.ItemDeVenda;

import java.util.List;

public interface CarrinhoDeComprasI {
    void adicionarItem(ItemDeVenda item);
    void removerItem(Long id);
    List <ItemDeVenda> listarItens();
}
