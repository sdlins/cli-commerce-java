package externo.catalogo;

import entity.Produto;

import java.math.BigDecimal;
import java.util.List;

public class CatalogoFake {

    private final List<Produto> produtos = List.of(
            new Produto(1L,
                    "Smart TV 50\" 4K Samsung 50U8600F Crystal HDR Tizen Alexa e Xbox Gaming",
                    """
                            Imagens em 4K com cores vibrantes e contrastes surpreendentes.
                            A Samsung Crystal UHD 4K U8600F transforma a forma como você assiste TV. Com o poderoso
                            Processador Crystal 4K, a TV é capaz de otimizar qualquer conteúdo para uma resolução
                            próxima ao 4K, oferecendo quatro vezes mais definição que o Full HD. A tecnologia HDR com
                            realce de contraste proporciona mais brilho e profundidade nos detalhes, tanto em cenas
                            claras quanto nas mais escuras, garantindo uma experiência visual mais imersiva e realista.
                            Tudo isso em uma tela de 50 polegadas que entrega qualidade de imagem de cinema direto na
                            sua sala.
                            """,
                    3.89,
                    160.0,
                    90.0,
                    4.0,
                    BigDecimal.valueOf(2231.07)
                    ),
            new Produto(2L,
                    "Steam Machine V2026 Valve",
                    """
                            A Steam Machine é o novo "console" que permitirá jogar títulos de PC diretamente na 
                            televisão com "mais de seis vezes a potência do Steam Deck". Anunciado pela Valve nesta 
                            quarta-feira (12), o novo hardware dará acesso à Biblioteca Steam do usuário. Seu lançamento 
                            está previsto para início de 2026, mas o preço ainda não foi divulgado. Além disso, a nova 
                            versão do Steam Controller e o headset de realidade virtual Steam Frame também foram 
                            revelados.
                            """,
                    1.7,
                    40.0,
                    15.0,
                    40.0,
                    BigDecimal.valueOf(5850.0))
            );

    public List<Produto> listarProdutos() {
        return this.produtos;
    }

    public Produto getProduto(Long id) {
        return this.listarProdutos().stream()
                .filter(p -> p.id().equals(id))
                .findAny()
                .orElseThrow(() -> new RuntimeException("Produto " + id + " não encontrado!"));
    }
}