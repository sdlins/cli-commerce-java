import adapter.CarrinhoFakeAdapter;
import adapter.CatalogoFakeAdapter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CatalogoFakeAdapter catalogoFakeAdapter = new CatalogoFakeAdapter();
        CarrinhoFakeAdapter carrinhoFakeAdapter = new CarrinhoFakeAdapter();

        Loja loja = new Loja(catalogoFakeAdapter, carrinhoFakeAdapter);
        try {
            loja.executar();
        } catch (RuntimeException e) {
            System.out.println("Erro: ocorreu um problema! Detalhes: " + e.getMessage());
        }
    }
}