import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class Emenda {
    protected int ano;
    protected String autor;
    protected double valorTotal;
    protected List<Documento> documentos;
    protected Map<String, String> convenios;

    public Emenda(int ano, String autor, double valorTotal) {
        this.ano = ano;
        this.autor = autor;
        this.valorTotal = valorTotal;
        this.documentos = new ArrayList<>();
        this.convenios = new HashMap<>();
    }

    public void adicionarDocumento(Documento doc) {
        documentos.add(doc);
    }

    public void adicionarConvenio(String nome, String link) {
        convenios.put(nome, link);
    }

    public double calcularTotalPorFase(String fase) {
        double total = 0;
        for (Documento doc : documentos) {
            if (doc.getFase().equalsIgnoreCase(fase)) {
                total += doc.getValor();
            }
        }
        return total;
    }

    public void imprimirDocumentos() {
        for (Documento doc : documentos) {
            System.out.println(doc);
        }
    }

    public void imprimirConvenios() {
        for (Map.Entry<String, String> entry : convenios.entrySet()) {
            System.out.println("Convênio: " + entry.getKey() + " | Link: " + entry.getValue());
        }
    }

    public abstract void imprimirDados();
}