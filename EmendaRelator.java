public class EmendaRelator extends Emenda {
    private String relator;

    public EmendaRelator(int ano, String autor, double valorTotal, String relator) {
        super(ano, autor, valorTotal);
        this.relator = relator;
    }

    @Override
    public void imprimirDados() {
        System.out.println("Emenda de Relator - Ano: " + ano + ", Autor: " + autor +
                ", Valor: " + valorTotal + ", Relator: " + relator);
    }
}