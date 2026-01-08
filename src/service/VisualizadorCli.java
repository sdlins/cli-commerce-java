package service;

import dto.ProdutoExibicaoDTO;
import externo.calculador_de_frete.LinhaFrete;
import interfaces.CalculadorDeFreteI;
import interfaces.CarrinhoDeComprasI;
import interfaces.CatalogoDeProdutosI;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class VisualizadorCli {
    CatalogoDeProdutosI catalogo;
    CarrinhoDeComprasI carrinho;
    CalculadorDeFreteI calculadorDeFrete;

    public VisualizadorCli(CatalogoDeProdutosI catalogo,
                           CarrinhoDeComprasI carrinho,
                           CalculadorDeFreteI calculadorDeFrete) {
        this.catalogo = catalogo;
        this.carrinho = carrinho;
        this.calculadorDeFrete = calculadorDeFrete;
    }

    public void listarProdutosDoCatalogo() {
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

    public void visualizarCarrinho() {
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

    public void visualizarCarrinho(Map<Long, LinhaFrete> matrizFrete) {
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

    public void exibirBoasVindas() {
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

    public void digitar(String mensagem, Integer milissegundos) {
        if (milissegundos == null) {
            milissegundos = 5;
        }

        for (char c : mensagem.toCharArray()) {
            System.out.print(c);
            this.pausar(milissegundos);
        }
    }

    public void digitar(String mensagem){
        this.digitar(mensagem, 3);
    }

    public void pausar(int milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            System.out.println("Houve uma interrupção");
        }
    }
}