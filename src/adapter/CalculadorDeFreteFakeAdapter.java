package adapter;

import externo.calculador_de_frete.CalculadorFreteFake;
import externo.calculador_de_frete.DadosFrete;
import externo.calculador_de_frete.LinhaFrete;
import interfaces.CalculadorDeFreteI;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class CalculadorDeFreteFakeAdapter implements CalculadorDeFreteI {

    private final CalculadorFreteFake calculador;

    public CalculadorDeFreteFakeAdapter() {
        this.calculador = new CalculadorFreteFake();
    }

    @Override
    public boolean validarCep(String cep) {
        return this.calculador.validarCep(cep);
    }

    @Override
    public LinhaFrete calcularFrete(DadosFrete dados) {
        return this.calculador.calcularFrete(dados);
    }

    @Override
    public Map<Long, LinhaFrete> calcularFrete(List<DadosFrete> listaDeDados) {
        return this.calculador.calcularFrete(listaDeDados);
    }

    @Override
    public BigDecimal valorTotalFrete(List<DadosFrete> listaDeDados) {
        return this.calculador.valorTotalFrete(listaDeDados);
    }

    @Override
    public BigDecimal valorTotalFrete(Map<Long, LinhaFrete> matrizFrete) {
        return this.calculador.valorTotalFrete(matrizFrete);
    }
}