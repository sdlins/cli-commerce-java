package dto;

import java.math.BigDecimal;

public record ProdutoExibicaoDTO(Long id, String nome, BigDecimal preco) {
    @Override
    public String toString() {
        return "%d  |   %s  |   %.2f".formatted(id, nome, preco);
    }
}
