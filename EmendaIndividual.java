public class EmendaIndividual extends Emenda {
    private String tipo;

    public EmendaIndividual(int ano, String autor, double valorTotal, String tipo) {
        super(ano, autor, valorTotal);
        this.tipo = tipo;
    }

    @Override
    public void imprimirDados() {
        System.out.println("Emenda Individual - Ano: " + ano + ", Autor: " + autor +
                ", Valor: " + valorTotal + ", Tipo: " + tipo);
    }
}