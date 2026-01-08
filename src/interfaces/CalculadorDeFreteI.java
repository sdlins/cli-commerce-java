package interfaces;

import externo.calculador_de_frete.DadosFrete;
import externo.calculador_de_frete.LinhaFrete;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface CalculadorDeFreteI {
    boolean validarCep(String cep);
    LinhaFrete calcularFrete(DadosFrete dados);
    Map<Long, LinhaFrete> calcularFrete(List<DadosFrete> listaDeDados);
    BigDecimal valorTotalFrete(List<DadosFrete> listaDeDados);
    BigDecimal valorTotalFrete(Map<Long, LinhaFrete>  matrizFrete);
}