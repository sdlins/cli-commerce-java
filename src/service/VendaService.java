package service;

import entity.ItemDeVenda;
import externo.calculador_de_frete.DadosFrete;
import externo.calculador_de_frete.LinhaFrete;
import interfaces.CalculadorDeFreteI;
import interfaces.CarrinhoDeComprasI;

import java.util.List;
import java.util.Map;

public class VendaService {
    private final String cep;
    private final CarrinhoDeComprasI carrinho;
    private final CalculadorDeFreteI calculadorDeFrete;

    public VendaService(String cep,
                        CarrinhoDeComprasI carrinho,
                        CalculadorDeFreteI calculadorDeFrete) {
        this.cep = cep;
        this.carrinho = carrinho;
        this.calculadorDeFrete = calculadorDeFrete;
    }

    public Map<Long, LinhaFrete> calcularFrete() {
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
}