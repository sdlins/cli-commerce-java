package interfaces;

import externo.estoque.ItemDeEstoque;

import java.util.List;

public interface ControleDeEstoqueI {
    boolean possuiEstoque(long id, int quantidade);
    int quantidadeNoEstoque(long id);
    boolean adicionarAoEstoque(ItemDeEstoque item);
    boolean removerDoEstoque(long id);
    boolean reduzirEstoque(long id, int quantidade);
    boolean aumentarEstoque(long id, int quantidade);
    List<ItemDeEstoque> listarItens();
}