public class Documento {
    private String data;
    private String fase;
    private double valor;

    public Documento(String data, String fase, double valor) {
        this.data = data;
        this.fase = fase;
        this.valor = valor;
    }

    public String getFase() {
        return fase;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Documento[data=" + data + ", fase=" + fase + ", valor=" + valor + "]";
    }
}