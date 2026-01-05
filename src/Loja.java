import interfaces.CarrinhoDeComprasI;
import interfaces.CatalogoDeProdutosI;

import java.math.BigDecimal;
import java.util.List;

public class Loja {
    private String cep;
    private CarrinhoDeComprasI carrinho;
    private CatalogoDeProdutosI catalogo;

    private record ProdutoExibicao(Long id, String nome, BigDecimal preco){};

    public Loja(CatalogoDeProdutosI catalogo) {
//        CarrinhoDeComprasI carrinho,
//        this.carrinho = carrinho;
        this.catalogo = catalogo;
    }

    public void executar() {
        // Boas-vindas;
        exibirBoasVindas();

        // Listar produtos (ID - Nome - Preço)

        // Testando record local;
        List<ProdutoExibicao> produtosExibicao = this.catalogo.listarProdutos().stream()
                        .map(p -> new ProdutoExibicao(p.id(), p.nome(), p.preco()))
                        .toList();

        produtosExibicao.forEach(System.out::println);

        // Solicitar ao usuário escolher um produto (ID);
        // Solicitar ao usuário definir a quantidade;
        // Gera ItemDeVenda a partir dos dados do produto e adiciona ao Carrinho;
        // Repetir até o usuário informar que terminou;

        // Solicitar CEP da entrega;

        // Instanciar VendaService e repassar o Carrinho;
        // Solicitar fechamento da venda;
    }

    private static void exibirBoasVindas() {
        String mensagem = """
                
                BEM-VINDO AO
                
                  ______   __        ______         ______    ______   __       __  __       __  ________  _______    ______   ________\s
                 /      \\ /  |      /      |       /      \\  /      \\ /  \\     /  |/  \\     /  |/        |/       \\  /      \\ /        |
                /$$$$$$  |$$ |      $$$$$$/       /$$$$$$  |/$$$$$$  |$$  \\   /$$ |$$  \\   /$$ |$$$$$$$$/ $$$$$$$  |/$$$$$$  |$$$$$$$$/\s
                $$ |  $$/ $$ |        $$ | ______ $$ |  $$/ $$ |  $$ |$$$  \\ /$$$ |$$$  \\ /$$$ |$$ |__    $$ |__$$ |$$ |  $$/ $$ |__   \s
                $$ |      $$ |        $$ |/      |$$ |      $$ |  $$ |$$$$  /$$$$ |$$$$  /$$$$ |$$    |   $$    $$< $$ |      $$    |  \s
                $$ |   __ $$ |        $$ |$$$$$$/ $$ |   __ $$ |  $$ |$$ $$ $$/$$ |$$ $$ $$/$$ |$$$$$/    $$$$$$$  |$$ |   __ $$$$$/   \s
                $$ \\__/  |$$ |_____  _$$ |_       $$ \\__/  |$$ \\__$$ |$$ |$$$/ $$ |$$ |$$$/ $$ |$$ |_____ $$ |  $$ |$$ \\__/  |$$ |_____\s
                $$    $$/ $$       |/ $$   |      $$    $$/ $$    $$/ $$ | $/  $$ |$$ | $/  $$ |$$       |$$ |  $$ |$$    $$/ $$       |
                 $$$$$$/  $$$$$$$$/ $$$$$$/        $$$$$$/   $$$$$$/  $$/      $$/ $$/      $$/ $$$$$$$$/ $$/   $$/  $$$$$$/  $$$$$$$$/\s
                
                      XXX                               \s
                    XX   XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
                  XX    XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
                XX   XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
                  XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
                   XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
                   XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
                   XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX\s
                   XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX  \s
                   XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX    \s
                       XXXXXX                           \s
                         XXXXXXXXXXXXXXXXXXXXXXXXX      \s
                          XXXXXXXXXXXXXXXXXXXXXXXX      \s
                           XXX               XXX        \s
                          X X X             X X X       \s
                           XXX               XXX        \s
                
                """;
        System.out.println(mensagem);
    }
}
