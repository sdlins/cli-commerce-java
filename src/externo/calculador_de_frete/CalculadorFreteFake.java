package externo.calculador_de_frete;

import interfaces.CalculadorDeFreteI;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculadorFreteFake implements CalculadorDeFreteI {

    @Override
    public boolean validarCep(String cep) {
        return cep.matches("\\d{5}-\\d{3}");
    }

    @Override
    public LinhaFrete calcularFrete(DadosFrete dados) {
        BigDecimal valorFrete = dados.precoUnitario().multiply(new BigDecimal("0.05"));
        valorFrete = valorFrete.multiply(BigDecimal.valueOf(dados.quantidade()));
        valorFrete = valorFrete.add(BigDecimal.valueOf(dados.pesoUnitario() * 0.01));
        valorFrete = valorFrete.add(BigDecimal.valueOf(dados.volumeUnitario().getVolumeTotal() * 0.011));

        return new LinhaFrete(dados, valorFrete);
    }

    @Override
    public Map<Long, LinhaFrete> calcularFrete(List<DadosFrete> listaDeDados) {
        return listaDeDados.stream()
                .collect(Collectors.toUnmodifiableMap(
                        DadosFrete::idItem,
                        this::calcularFrete
                ));
    }

    @Override
    public BigDecimal valorTotalFrete(List<DadosFrete> listaDeDados) {
        return this.calcularFrete(listaDeDados).values().stream()
                .map(LinhaFrete::valorCalculado)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public BigDecimal valorTotalFrete(Map<Long, LinhaFrete> matrizFrete) {
        return matrizFrete.values().stream()
                .map(LinhaFrete::valorCalculado)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}