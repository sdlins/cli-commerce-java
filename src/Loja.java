import dto.ProdutoExibicaoDTO;
import interfaces.CarrinhoDeComprasI;
import interfaces.CatalogoDeProdutosI;

import java.util.List;
import java.util.Scanner;

public class Loja {
    private String cep;
    private CarrinhoDeComprasI carrinho;
    private final CatalogoDeProdutosI catalogo;

    public Loja(CatalogoDeProdutosI catalogo) {
//        CarrinhoDeComprasI carrinho,
//        this.carrinho = carrinho;
        this.catalogo = catalogo;
    }

    public void executar() {
        // Boas-vindas;
        exibirBoasVindas();

        try (Scanner scanner = new Scanner(System.in)) {
            String inputDoUsuario = "";
            Long idDoProduto = 0L;
            Integer quantidade = 0;

            do {
                // Listar produtos (ID - Nome - Preço)
                List<ProdutoExibicaoDTO> produtosExibicao = this.catalogo.listarProdutos().stream()
                        .map(p -> new ProdutoExibicaoDTO(p.id(), p.nome(), p.preco()))
                        .toList();

                System.out.println();
                System.out.println("##### LISTA DE PRODUTOS ############################################################");

                System.out.println();
                produtosExibicao.forEach(System.out::println);
                System.out.println();

                System.out.println("####################################################################################");
                System.out.println();

                System.out.println("Digite a informação solicitada ou FECHAR para concluir a compra.");
                System.out.println();

                while (true) {
                    System.out.print("Digite o ID do produto: ");
                    inputDoUsuario = scanner.nextLine();

                    if (inputDoUsuario.equalsIgnoreCase("fechar")) {
                        tratarFechamento();
                        return;
                    }

                    try {
                        idDoProduto = Long.valueOf(inputDoUsuario);

                        if (catalogo.getProduto(idDoProduto) == null) {
                            throw new RuntimeException("Produto não encontrado no catálogo!");
                        }

                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("ID inválido!");
                    } catch (RuntimeException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                }

                while (true) {
                    System.out.print("Digite a QUANTIDADE desejada (negativo para remover): ");
                    inputDoUsuario = scanner.nextLine();

                    if (inputDoUsuario.equalsIgnoreCase("fechar")) {
                        tratarFechamento();
                        return;
                    }

                    try {
                        quantidade = Integer.valueOf(inputDoUsuario);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Quantidade inválida!");
                    }
                }

                if (!idDoProduto.equals(0) && !quantidade.equals(0)) {
                    System.out.println();
                    System.out.println("Você escolheu o Produto " + idDoProduto + " | Quantidade: " + quantidade);
                } else {
                    System.out.println("Há informações inválidas. Tente novamente!");
                }

            } while (!inputDoUsuario.equals("fechar"));
        }

        // Gera ItemDeVenda a partir dos dados do produto e adiciona ao Carrinho;
        // Repetir até o usuário informar que terminou;

        // Solicitar CEP da entrega;

        // Instanciar VendaService e repassar o Carrinho;
        // Solicitar fechamento da venda;
    }

    private void exibirBoasVindas() {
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

    private void tratarFechamento() {
        System.out.println("Encerrando o CLI-COMMERCE!");
        System.out.println("Agradecemos a preferência!");
    }
}
