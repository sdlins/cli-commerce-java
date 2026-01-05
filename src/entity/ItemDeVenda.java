package entity;

import java.math.BigDecimal;

public record ItemDeVenda(
        Long id,
        String nome,
        String descricao,
        Double peso,
        Volume volume,
        BigDecimal preco,
        Integer quantidade
) {
}
