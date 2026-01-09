package service;

import entity.ItemDeVenda;
import externo.calculador_de_frete.DadosFrete;
import externo.calculador_de_frete.LinhaFrete;
import externo.carrinho.LinhaCarrinho;
import interfaces.CalculadorDeFreteI;
import interfaces.CarrinhoDeComprasI;
import interfaces.ControleDeEstoqueI;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class VendaService {
    private final String cep;
    private final CarrinhoDeComprasI carrinho;
    private final CalculadorDeFreteI calculadorDeFrete;
    private final ControleDeEstoqueI estoque;

    public VendaService(String cep,
                        CarrinhoDeComprasI carrinho,
                        CalculadorDeFreteI calculadorDeFrete,
                        ControleDeEstoqueI estoque) {
        this.cep = cep;
        this.carrinho = carrinho;
        this.calculadorDeFrete = calculadorDeFrete;
        this.estoque = estoque;
    }

    public List<LinhaCarrinho> linhasCarrinho() {
        return this.carrinho.listarItens().values().stream().toList();
    }

    public Map<Long, LinhaFrete> matrizFrete() {
        // Converte dados do carrinho para formato esperado no calculador de frete;
        List<DadosFrete> listaDeDados = this.carrinho.listarItens().values().stream()
                .map(linhaCarrinho -> {
                    ItemDeVenda item = linhaCarrinho.itemDeVenda();
                    return new DadosFrete(item.id(),
                            item.preco(),
                            item.peso(),
                            item.volume(),
                            linhaCarrinho.quantidade(),
                            cep);
                }).toList();

        // calcula o frete a partir da lista de dados, que é uma List<DadosFrete>;
        return this.calculadorDeFrete.calcularFrete(listaDeDados);
    }

    public BigDecimal valorTotalCarrinho() {
        return this.carrinho.valorTotal();
    }

    public BigDecimal valorTotalFrete() {
        return this.calculadorDeFrete.valorTotalFrete(this.matrizFrete());
    }

    public boolean verificarEstoque() {
        return this.carrinho.listarItens().values().stream()
                .allMatch(linhaCarrinho -> {
                    Long idItem = linhaCarrinho.itemDeVenda().id();
                    Integer quantidade = linhaCarrinho.quantidade();
                    return this.estoque.possuiEstoque(idItem, quantidade);
                });
    }
}