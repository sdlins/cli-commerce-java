package service;

import dto.ProdutoExibicaoDTO;
import externo.calculador_de_frete.LinhaFrete;
import externo.carrinho.LinhaCarrinho;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class VisualizadorCli {

    public void listarProdutosDoCatalogo(List<ProdutoExibicaoDTO> produtosExibicao) {
        System.out.println();
        this.digitar("##### LISTA DE PRODUTOS ############################################################\n");

        System.out.println();
        produtosExibicao.forEach(System.out::println);
        System.out.println();

        this.digitar("####################################################################################\n");
        System.out.println();
    }

    // Visualizar o carrinho sem frete;
    public void visualizarCarrinho(List<LinhaCarrinho> linhas, BigDecimal valorTotalCarrinho) {
        this.digitar("\n\n\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2 CARRINHO DE COMPRAS:\n\n");

        if (linhas.isEmpty()) {
            this.digitar("\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2  Seu carrinho está vazio!\n\n");
        }

        linhas.forEach(linha -> this.digitar(("\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2  > \uD83D\uDED2 " +
                "(%d) %s - %d unid. - Valor Unit.: %.2f - Valor Total: %.2f %n").formatted(
                linha.itemDeVenda().id(),
                linha.itemDeVenda().nome(),
                linha.quantidade(),
                linha.itemDeVenda().preco(),
                linha.valor())));

        System.out.println();
        this.digitar("VALOR TOTAL DO CARRINHO: %.2f\n\n".formatted(valorTotalCarrinho));

        this.pausar(1000);
    }

    // Visualizar o carrinho com frete;
    public void visualizarCarrinho(Map<Long, LinhaCarrinho> matrizCarrinho,
                                   Map<Long, LinhaFrete> matrizFrete,
                                   BigDecimal valorTotalCarrinho,
                                   BigDecimal valorTotalFrete
    ) {
        this.digitar("\n\n\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2 CARRINHO DE COMPRAS [COM FRETE]:\n\n");

        if (matrizCarrinho.isEmpty()) {
            this.digitar("\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2 Seu carrinho está vazio!\n\n");
        }

        matrizCarrinho.forEach((id, linhaCarrinho) -> {
            LinhaFrete linhaFrete = matrizFrete.get(id);
            String textoDaLinha = ("\uD83D\uDED2\uD83D\uDED2\uD83D\uDED2  > \uD83D\uDED2 " +
                    "(%d) %s - %d unid. - Valor Unit.: %.2f - Valor: %.2f - Frete: %.2f %n").formatted(
                        linhaCarrinho.itemDeVenda().id(),
                        linhaCarrinho.itemDeVenda().nome(),
                        linhaCarrinho.quantidade(),
                        linhaCarrinho.itemDeVenda().preco(),
                        linhaCarrinho.valor(),
                        linhaFrete.valorCalculado());
            this.digitar(textoDaLinha);
        });

        System.out.println();
        this.digitar("VALOR TOTAL DOS PRODUTOS: %.2f\n".formatted(valorTotalCarrinho));
        this.digitar("VALOR TOTAL DO FRETE: %.2f\n".formatted(valorTotalFrete));
        this.digitar("VALOR TOTAL DO CARRINHO: %.2f\n\n".formatted(valorTotalCarrinho.add(valorTotalFrete)));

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

    public void exibirConfirmacaoDeCompra() {
        this.exibir(null);

        this.digitar("\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89" +
                "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89" +
                "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\n");

        this.digitar("\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 ✅ Sua compra foi concluída com sucesso! \uD83C\uDF89\n");
        this.digitar("\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89    Agradecemos a preferência!            \uD83C\uDF89\n");

        this.digitar("\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89" +
                "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89" +
                "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89\n");
    }

    public void exibir(Object conteudo) {
        if (conteudo == null) {
            System.out.println();
            return;
        }
        System.out.println(conteudo);
    }

    public void erro(Object conteudo) {
        if (conteudo == null) {
            System.err.println();
            this.pausar(250);
            return;
        }
        System.err.println(conteudo);
        this.pausar(250);
    }

    public void digitar(String mensagem, Integer milissegundos) {
        if (milissegundos == null) {
            milissegundos = 5;
        }

        for (char c : mensagem.toCharArray()) {
            System.out.print(c);
            System.out.flush();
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