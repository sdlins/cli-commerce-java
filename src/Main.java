import adapter.CalculadorDeFreteFakeAdapter;
import adapter.CarrinhoFakeAdapter;
import adapter.CatalogoFakeAdapter;
import adapter.ControleDeEstoqueFakeAdapter;
import service.VisualizadorCli;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CatalogoFakeAdapter catalogo = new CatalogoFakeAdapter();
        CarrinhoFakeAdapter carrinho = new CarrinhoFakeAdapter();
        CalculadorDeFreteFakeAdapter frete = new CalculadorDeFreteFakeAdapter();
        ControleDeEstoqueFakeAdapter estoque = new ControleDeEstoqueFakeAdapter();
        VisualizadorCli visualizadorCli = new VisualizadorCli();

        Loja loja = new Loja(catalogo, carrinho, frete, estoque, visualizadorCli);

        try {
            loja.executar();
        } catch (RuntimeException e) {
            System.out.println("Erro: ocorreu um problema! Detalhes: " + e.getMessage());
        }
    }
}