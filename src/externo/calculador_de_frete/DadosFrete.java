package externo.calculador_de_frete;

import entity.Volume;

import java.math.BigDecimal;

public record DadosFrete(
        Long idItem,
        BigDecimal precoUnitario,
        Double pesoUnitario,
        Volume volumeUnitario,
        Integer quantidade,
        String cepEntrega
        ) {
}