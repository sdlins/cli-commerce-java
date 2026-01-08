import adapter.CalculadorDeFreteFakeAdapter;
import adapter.CarrinhoFakeAdapter;
import adapter.CatalogoFakeAdapter;
import service.VisualizadorCli;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CatalogoFakeAdapter catalogoFakeAdapter = new CatalogoFakeAdapter();
        CarrinhoFakeAdapter carrinhoFakeAdapter = new CarrinhoFakeAdapter();
        CalculadorDeFreteFakeAdapter calculadorDeFreteFakeAdapter = new CalculadorDeFreteFakeAdapter();
        VisualizadorCli visualizadorCli = new VisualizadorCli(catalogoFakeAdapter, carrinhoFakeAdapter, calculadorDeFreteFakeAdapter);

        Loja loja = new Loja(catalogoFakeAdapter, carrinhoFakeAdapter, calculadorDeFreteFakeAdapter, visualizadorCli);

        try {
            loja.executar();
        } catch (RuntimeException e) {
            System.out.println("Erro: ocorreu um problema! Detalhes: " + e.getMessage());
        }
    }
}