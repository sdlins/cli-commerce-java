import dto.ProdutoExibicaoDTO;
import entity.ItemDeVenda;
import entity.Medida;
import entity.Produto;
import entity.Volume;
import exception.FechamentoSolicitadoException;
import exception.ProdutoNaoEncontradoException;
import externo.carrinho.LinhaCarrinho;
import interfaces.CalculadorDeFreteI;
import interfaces.CarrinhoDeComprasI;
import interfaces.CatalogoDeProdutosI;
import interfaces.ControleDeEstoqueI;
import service.VendaService;
import service.VisualizadorCli;

import java.util.List;
import java.util.Scanner;

public class Loja {
    private String cep;
    private final CarrinhoDeComprasI carrinho;
    private final CatalogoDeProdutosI catalogo;
    private final CalculadorDeFreteI calculadorDeFrete;
    private final ControleDeEstoqueI estoque;
    private final VisualizadorCli visualizadorCli;

    public Loja(CatalogoDeProdutosI catalogo,
                CarrinhoDeComprasI carrinho,
                CalculadorDeFreteI calculadorDeFrete,
                ControleDeEstoqueI estoque,
                VisualizadorCli visualizadorCli) {
        this.carrinho = carrinho;
        this.catalogo = catalogo;
        this.calculadorDeFrete = calculadorDeFrete;
        this.estoque = estoque;
        this.visualizadorCli = visualizadorCli;
    }

    public void executar() {
        this.visualizadorCli.exibirBoasVindas();

        try (Scanner scanner = new Scanner(System.in)) {
            fluxoDeVendaDeProdutos(scanner);
        }
    }

    private void fluxoDeVendaDeProdutos(Scanner scanner) {
        this.subFluxoSelecionarProdutos(scanner);

        List<LinhaCarrinho> linhasCarrinho = this.carrinho.listarItens().values().stream().toList();
        this.visualizadorCli.visualizarCarrinho(linhasCarrinho, this.carrinho.valorTotal());

        String cep = subFluxoSolicitarCep(scanner);

        VendaService vendaService = new VendaService(cep, this.carrinho, this.calculadorDeFrete, this.estoque);

        this.visualizadorCli.visualizarCarrinho(
                this.carrinho.listarItens(),
                vendaService.matrizFrete(),
                vendaService.valorTotalCarrinho(),
                vendaService.valorTotalFrete());

        this.visualizadorCli.pausar(1000);

        if (subFluxoEncerrarCompra(scanner)) {
            return;
        }

        if (!subfluxoConferirEstoque(scanner)) {
            return;
        }

        this.visualizadorCli.exibirConfirmacaoDeCompra();
    }

    private boolean subfluxoConferirEstoque(Scanner scanner) {
        this.visualizadorCli.digitar("Verificando estoque dos itens...\n");
        List<LinhaCarrinho> linhasSemEstoque = this.carrinho.listarItens().values().stream()
                .filter(linhaCarrinho -> linhaCarrinho.quantidade() > this.estoque.quantidadeNoEstoque(linhaCarrinho.itemDeVenda().id()))
                .toList();

        if (!linhasSemEstoque.isEmpty()) {
            String termo = linhasSemEstoque.size() < this.carrinho.listarItens().size() ? "Alguns" : "Todos";
            this.visualizadorCli.digitar("%s os itens do carrinho estão com estoque insuficiente!\n".formatted(termo));

            linhasSemEstoque.forEach(linhaCarrinho -> {
                Long idItem = linhaCarrinho.itemDeVenda().id();
                String nomeItem = linhaCarrinho.itemDeVenda().nome();
                Integer quantidadeDesejada = linhaCarrinho.quantidade();
                int quantidadeNoEstoque = this.estoque.quantidadeNoEstoque(linhaCarrinho.itemDeVenda().id());
                this.visualizadorCli.digitar("(%d) %s ---> Quantidade desejada: %d | Quantidade disponível: %d".formatted(idItem, nomeItem, quantidadeDesejada, quantidadeNoEstoque));
            });

            this.visualizadorCli.digitar("Por favor, ajuste as quantidades ou escolha outros produtos!\n");

            this.fluxoDeVendaDeProdutos(scanner);
            return false;
        }

        this.visualizadorCli.digitar("Todos os itens possuem estoque suficiente.\n");
        return true;
    }

    private boolean subFluxoEncerrarCompra(Scanner scanner) {
        this.visualizadorCli.digitar("Deseja adicionar mais produtos? (s/n): ");
        String confirmaEncerramento = scanner.nextLine();

        if (confirmaEncerramento.equalsIgnoreCase("s")) {
            this.fluxoDeVendaDeProdutos(scanner);
            return true;
        }
        return false;
    }

    private String subFluxoSolicitarCep(Scanner scanner) {
        while (true) {
            this.visualizadorCli.exibir("Informe o CEP desejado para a entrega dos produtos. Formato 00000-000: ");
            String cepDaEntrega = scanner.nextLine();

            if (!this.calculadorDeFrete.validarCep(cepDaEntrega)) {
                this.visualizadorCli.exibir("CEP Inválido!");
                this.visualizadorCli.pausar(1000);
                continue;
            }

            this.visualizadorCli.digitar("Confirma o CEP %s? (s/n): ".formatted(cepDaEntrega), 1);
            String confirmacao = scanner.nextLine();

            if (confirmacao.equalsIgnoreCase("s")) {
                return cepDaEntrega;
            }
        }
    }

    private void subFluxoSelecionarProdutos(Scanner scanner) {
        Produto produto;
        Integer quantidade;

        while (true) {
            List<ProdutoExibicaoDTO> produtoExibicaoDTOS = this.catalogo.listarProdutos().stream()
                    .map(p -> new ProdutoExibicaoDTO(p.id(), p.nome(), p.preco()))
                    .toList();

            this.visualizadorCli.listarProdutosDoCatalogo(produtoExibicaoDTOS);

            System.out.println("\uD83D\uDED2 Digite a informação solicitada ou CARRINHO para exibir o carrinho ou FECHAR para concluir a compra.");
            System.out.println();

            try {
                produto = obterProduto(scanner);
                quantidade = capturarQuantidade(scanner);

            } catch (FechamentoSolicitadoException e) {
                return;
            }

            if (!this.estoque.possuiEstoque(produto.id(), this.carrinho.quantidadeDoItem(produto.id())  + quantidade)) {
                this.visualizadorCli.exibir(null);
                this.visualizadorCli.erro("\uD83D\uDED1 Não temos a quantidade informada em estoque!");
                this.visualizadorCli.digitar("Há %d unidade(s) disponíveis. Por favor, ajuste a quantidade ou escolha outro produto!\n".formatted(this.estoque.quantidadeNoEstoque(produto.id())));
                this.visualizadorCli.pausar(1000);
                continue;
            }

            Volume volume = new Volume(produto.altura(), produto.largura(), produto.profundidade(), Medida.CENTIMETRO);
            ItemDeVenda itemDeVenda = new ItemDeVenda(produto.id(), produto.nome(), produto.descricao(), produto.peso(), volume, produto.preco());
            carrinho.adicionarItem(itemDeVenda, quantidade);

            System.out.println();
            System.out.println("\uD83D\uDC4F\uD83D\uDC4F\uD83D\uDC4F\uD83D\uDC4F\uD83D\uDC4F");
            this.visualizadorCli.digitar("\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 OPERAÇÃO REALIZADA! \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\n");
            System.out.printf("✅ Você " + ( quantidade > 0 ? "adicionou" : "removeu" ) + " %d unidade(s) do produto '%d | %s'.", Math.abs(quantidade), produto.id(), produto.nome());
            System.out.println();
            System.out.println();

            this.visualizadorCli.pausar(1500);

            this.visualizadorCli.digitar("\uD83D\uDC49 Escolha o próximo produto...\n", 8);
            this.visualizadorCli.pausar(1000);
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
                this.visualizadorCli.pausar(500);
            } catch (ProdutoNaoEncontradoException e) {
                System.out.println("Erro: " + e.getMessage() + "\n");
                this.visualizadorCli.pausar(500);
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
                this.visualizadorCli.pausar(500);
            }
        }
    }

    private boolean tratarFluxoAlternativo(String inputDoUsuario) {
        if (inputDoUsuario.equalsIgnoreCase("fechar")) {
            throw new FechamentoSolicitadoException();
        }

        if (inputDoUsuario.equalsIgnoreCase("carrinho")) {
            this.visualizadorCli.visualizarCarrinho(this.carrinho.listarItens().values().stream().toList(), this.carrinho.valorTotal());
            return true;
        }

        return false;
    }

    private void tratarFechamento() {
        System.out.println("Encerrando o CLI-COMMERCE!");
        System.out.println("Agradecemos a preferência!");
        // System.exit(0);
    }
}