package externo.carrinho;

import entity.ItemDeVenda;

import java.math.BigDecimal;

public record LinhaCarrinho (
    ItemDeVenda itemDeVenda,
    Integer quantidade,
    BigDecimal valor
) {
}