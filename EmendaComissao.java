import java.util.ArrayList;
import java.util.List;

public class EmendaComissao extends Emenda {
    private String linkComissao;
    private List<String> membros;
    private String linkRelatorio;

    public EmendaComissao(int ano, String autor, double valorTotal, String linkComissao, String linkRelatorio) {
        super(ano, autor, valorTotal);
        this.linkComissao = linkComissao;
        this.linkRelatorio = linkRelatorio;
        this.membros = new ArrayList<>();
    }

    public void adicionarMembro(String nome) {
        membros.add(nome);
    }

    @Override
    public void imprimirDados() {
        System.out.println("Emenda de Comissão - Ano: " + ano + ", Autor: " + autor +
                ", Valor: " + valorTotal);
        System.out.println("Link Comissão: " + linkComissao);
        System.out.println("Relatório: " + linkRelatorio);
        System.out.println("Membros: " + membros);
    }
}