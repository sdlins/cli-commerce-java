package externo.catalogo;

import entity.Produto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import java.io.File;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.BufferedReader;


public class Catalogo {

    List<Produto> produtos = new ArrayList<>();

    public Catalogo() {
        carregaProdutos();
    }

    private void carregaProdutos() {
        File arquivo = new File("./src/files/catalogo.csv");
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";");
                Produto item = new Produto(Long.valueOf(partes[0]), partes[1], partes[2], Double.valueOf(partes[3]), Double.valueOf(partes[4]), Double.valueOf(partes[5]), Double.valueOf(partes[6]), BigDecimal.valueOf(2231.07));
                produtos.add(item);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Arquivo não localizado: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }

    }

    public List<Produto> listarProdutos() {
        return produtos;
    }

    public Produto getProduto(Long id) {
        return this.listarProdutos().stream()
                .filter(p -> p.id().equals(id))
                .findAny()
                .orElseThrow(() -> new RuntimeException("Produto " + id + " não encontrado!"));
    }

}
