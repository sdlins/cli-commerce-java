import dto.ProdutoExibicaoDTO;
import entity.ItemDeVenda;
import entity.Medida;
import entity.Produto;
import entity.Volume;
import exception.FechamentoSolicitadoException;
import exception.ProdutoNaoEncontradoException;
import externo.calculador_de_frete.DadosFrete;
import externo.calculador_de_frete.LinhaFrete;
import interfaces.CalculadorDeFreteI;
import interfaces.CarrinhoDeComprasI;
import interfaces.CatalogoDeProdutosI;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Loja {
    private String cep;
    private final CarrinhoDeComprasI carrinho;
    private final CatalogoDeProdutosI catalogo;
    private final CalculadorDeFreteI calculadorDeFrete;

    public Loja(CatalogoDeProdutosI catalogo, CarrinhoDeComprasI carrinho, CalculadorDeFreteI calculadorDeFrete) {
        this.carrinho = carrinho;
        this.catalogo = catalogo;
        this.calculadorDeFrete = calculadorDeFrete;
    }

    public void executar() {
        exibirBoasVindas();

        try (Scanner scanner = new Scanner(System.in)) {
            selecionarProdutos(scanner);
            visualizarCarrinho();

            while (true) {
                System.out.println("Informe o CEP desejado para a entrega dos produtos:");
                String cepDaEntrega = scanner.nextLine();

                if (!this.calculadorDeFrete.validarCep(cepDaEntrega)) {
                    System.out.println("CEP Inválido!");
                    this.pausar(1000);
                    continue;
                }

                System.out.printf("Confirma o CEP %s? (s/n)%n", cepDaEntrega);
                String confirmacao = scanner.nextLine();

                if (confirmacao.equalsIgnoreCase("s")) {
                    break;
                }
            }

            // converte dados do carrinho para formato esperado no calculador de frete;
            List<DadosFrete> listaDeDados = this.carrinho.listarItens().values().stream()
                    .map(linhaCarrinho -> {
                        ItemDeVenda item = linhaCarrinho.itemDeVenda();
                        return new DadosFrete(item.id(), item.preco(), item.peso(), item.volume(), linhaCarrinho.quantidade(), cep);
                    }).toList();

            Map<Long, LinhaFrete> matrizFrete = this.calculadorDeFrete.calcularFrete(listaDeDados);

            this.visualizarCarrinho(matrizFrete);
        }

        // Instanciar VendaService e repassar o Carrinho;
        // Solicitar fechamento da venda;
    }

    private void visualizarCarrinho() {
        this.digitar("\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2 CARRINHO DE COMPRAS:\n\n");

        if (carrinho.listarItens().isEmpty()) {
            this.digitar("\uD83D\uDEAB Seu carrinho está vazio!\n\n");
        }

        carrinho.listarItens().forEach((_, linha) -> this.digitar("➡ (%d) %s - %d unid. - Valor Unit.: %.2f - Valor Total: %.2f %n".formatted(
                linha.itemDeVenda().id(),
                linha.itemDeVenda().nome(),
                linha.quantidade(),
                linha.itemDeVenda().preco(),
                linha.valor())));

        System.out.println();
        this.digitar("VALOR TOTAL DO CARRINHO: %.2f\n\n".formatted(carrinho.valorTotal()));

        this.pausar(1000);
    }

    private void visualizarCarrinho(Map<Long, LinhaFrete> matrizFrete) {
        this.digitar("\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2 CARRINHO DE COMPRAS [COM FRETE]:\n\n");

        if (carrinho.listarItens().isEmpty()) {
            this.digitar("\uD83D\uDEAB Seu carrinho está vazio!\n\n");
        }

        carrinho.listarItens().forEach((id, linhaCarrinho) -> {
            LinhaFrete linhaFrete = matrizFrete.get(id);
            String textoDaLinha = "➡ (%d) %s - %d unid. - Valor Unit.: %.2f - Valor: %.2f - Frete: %.2f %n".formatted(
                    linhaCarrinho.itemDeVenda().id(),
                    linhaCarrinho.itemDeVenda().nome(),
                    linhaCarrinho.quantidade(),
                    linhaCarrinho.itemDeVenda().preco(),
                    linhaCarrinho.valor(),
                    linhaFrete.valorCalculado());
            this.digitar(textoDaLinha);
        });

        System.out.println();
        BigDecimal totalProdutos = this.carrinho.valorTotal();
        BigDecimal totalFrete = this.calculadorDeFrete.valorTotalFrete(matrizFrete);

        this.digitar("VALOR TOTAL DOS PRODUTOS: %.2f\n".formatted(totalProdutos));
        this.digitar("VALOR TOTAL DO FRETE: %.2f\n".formatted(totalFrete));
        this.digitar("VALOR TOTAL DO CARRINHO: %.2f\n\n".formatted(totalProdutos.add(totalFrete)));

        this.pausar(1000);
    }

    private void selecionarProdutos(Scanner scanner) {
        Produto produto;
        Integer quantidade;

        while (true) {
            listarProdutosDoCatalogo();

            System.out.println("\uD83D\uDED2 Digite a informação solicitada ou CARRINHO para exibir o carrinho ou FECHAR para concluir a compra.");
            System.out.println();

            try {
                produto = obterProduto(scanner);
                quantidade = capturarQuantidade(scanner);

            } catch (FechamentoSolicitadoException e) {
                return;
            }

            if (produto != null) {

                Volume volume = new Volume(produto.altura(), produto.largura(), produto.profundidade(), Medida.CENTIMETRO);
                ItemDeVenda itemDeVenda = new ItemDeVenda(produto.id(), produto.nome(), produto.descricao(), produto.peso(), volume, produto.preco());
                carrinho.adicionarItem(itemDeVenda, quantidade);

                System.out.println();
                System.out.println("\uD83D\uDC4F\uD83D\uDC4F\uD83D\uDC4F\uD83D\uDC4F\uD83D\uDC4F");
                this.digitar("\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 OPERAÇÃO REALIZADA! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\n");
                System.out.printf("✅ Você " + ( quantidade > 0 ? "adicionou" : "removeu" ) + " %d unidade(s) do produto '%d | %s'.", Math.abs(quantidade), produto.id(), produto.nome());
                System.out.println();
                System.out.println();

                this.pausar(1500);

                this.digitar("\uD83D\uDC49 Escolha o próximo produto...\n", 8);
                this.pausar(1000);
            } else {
                System.out.println("\uD83D\uDFE5 Há informações inválidas. Tente novamente!");
                this.pausar(1000);
            }
        }
    }

    private Produto obterProduto(Scanner scanner) {
        long idDoProduto;
        String inputDoUsuario;
        Produto produto;

        while (true) {
            System.out.print("Digite o ID do produto: ");
            inputDoUsuario = scanner.nextLine();

            if (tratarFluxoAlternativo(inputDoUsuario)) {
                continue;
            }

            try {
                idDoProduto = Long.parseLong(inputDoUsuario);
                produto = catalogo.getProduto(idDoProduto)
                        .orElseThrow(() -> new ProdutoNaoEncontradoException());
                break;

            } catch (NumberFormatException e) {
                System.out.println("ID inválido!\n");
                this.pausar(500);
            } catch (ProdutoNaoEncontradoException e) {
                System.out.println("Erro: " + e.getMessage() + "\n");
                this.pausar(500);
            }
        }

        return produto;
    }

    private Integer capturarQuantidade(Scanner scanner) {
        String inputDoUsuario;

        while (true) {
            System.out.print("Digite a QUANTIDADE desejada (negativo para remover): ");
            inputDoUsuario = scanner.nextLine();

            if (tratarFluxoAlternativo(inputDoUsuario)) {
                continue;
            }

            try {
                return Integer.valueOf(inputDoUsuario);
            } catch (NumberFormatException e) {
                System.out.println("Quantidade inválida!\n");
                this.pausar(500);
            }
        }
    }

    private boolean tratarFluxoAlternativo(String inputDoUsuario) {
        if (inputDoUsuario.equalsIgnoreCase("fechar")) {
            throw new FechamentoSolicitadoException();
        }

        if (inputDoUsuario.equalsIgnoreCase("carrinho")) {
            this.visualizarCarrinho();
            return true;
        }

        return false;
    }

    private void listarProdutosDoCatalogo() {
        // Listar produtos (ID - Nome - Preço)
        List<ProdutoExibicaoDTO> produtosExibicao = this.catalogo.listarProdutos().stream()
                .map(p -> new ProdutoExibicaoDTO(p.id(), p.nome(), p.preco()))
                .toList();

        System.out.println();
        this.digitar("##### LISTA DE PRODUTOS ############################################################\n");

        System.out.println();
        produtosExibicao.forEach(System.out::println);
        System.out.println();

        this.digitar("####################################################################################\n");
        System.out.println();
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
        this.digitar(mensagem, 1);
        this.pausar(1500);
    }

    private void tratarFechamento() {
        System.out.println("Encerrando o CLI-COMMERCE!");
        System.out.println("Agradecemos a preferência!");
        // System.exit(0);
    }

    private void digitar(String mensagem, Integer milissegundos) {
        if (milissegundos == null) {
            milissegundos = 5;
        }

        for (char c : mensagem.toCharArray()) {
            System.out.print(c);
            this.pausar(milissegundos);
        }
    }

    private void digitar(String mensagem){
        this.digitar(mensagem, 3);
    }

    private void pausar(int milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            System.out.println("Houve uma interrupção");
        }
    }
}