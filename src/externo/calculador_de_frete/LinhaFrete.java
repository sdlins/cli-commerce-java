package externo.calculador_de_frete;

import java.math.BigDecimal;

public record LinhaFrete(
        DadosFrete dados,
        BigDecimal valorCalculado
) {
}