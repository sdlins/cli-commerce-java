import adapter.*;
import service.VisualizadorCli;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CatalogoAlexandreAdapter catalogo = new CatalogoAlexandreAdapter();
        CarrinhoFakeAdapter carrinho = new CarrinhoFakeAdapter();
        CalculadorDeFreteFakeAdapter frete = new CalculadorDeFreteFakeAdapter();
        ControleDeEstoqueFakeAdapter estoque = new ControleDeEstoqueFakeAdapter();
        VisualizadorCli visualizadorCli = new VisualizadorCli();

        Loja loja = new Loja(catalogo, carrinho, frete, estoque, visualizadorCli);

        try {
            loja.executar();
        } catch (RuntimeException e) {
            System.err.println("Ocorreu um erro fatal: " + e.getMessage());
        }
    }
}
