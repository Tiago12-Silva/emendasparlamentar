import java.util.ArrayList;
import java.util.List;

public class EmendaBancada extends Emenda {
    private List<String> parlamentares;
    private String sugeridaPor;

    public EmendaBancada(int ano, String autor, double valorTotal, String sugeridaPor) {
        super(ano, autor, valorTotal);
        this.sugeridaPor = sugeridaPor;
        this.parlamentares = new ArrayList<>();
    }

    public void adicionarParlamentar(String nome) {
        parlamentares.add(nome);
    }

    @Override
    public void imprimirDados() {
        System.out.println("Emenda de Bancada - Ano: " + ano + ", Autor: " + autor +
                ", Valor: " + valorTotal + ", Sugerida por: " + sugeridaPor);
        System.out.println("Parlamentares: " + parlamentares);
    }
}