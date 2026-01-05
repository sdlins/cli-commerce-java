package entity;

import java.math.BigDecimal;

public record Produto (
        Long id,
        String nome,
        String descricao,
        Double peso,
        Double largura,
        Double altura,
        Double profundidade,
        BigDecimal preco
) {
}
