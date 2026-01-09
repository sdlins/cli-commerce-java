package externo.estoque;

public record ItemDeEstoque(
        Long id,
        Integer quantidade,
        String localizacao
) {
}