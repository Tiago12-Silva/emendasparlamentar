public class SistemaEmendas {
    public static void main(String[] args) {
        // Criando Emendas Individuais
        EmendaIndividual e1 = new EmendaIndividual(2025, "Deputado João", 500000, "Transferência Especial");
        e1.adicionarDocumento(new Documento("10/03/2025", "Empenho", 200000));
        e1.adicionarDocumento(new Documento("15/03/2025", "Pagamento", 150000));

        EmendaIndividual e2 = new EmendaIndividual(2025, "Senador Maria", 300000, "Finalidade Definida");
        EmendaIndividual e3 = new EmendaIndividual(2025, "Deputado Carlos", 250000, "Transferência Especial");

        // Criando Emendas de Bancada
        EmendaBancada b1 = new EmendaBancada(2025, "Bancada PE", 1000000, "Deputado José");
        b1.adicionarParlamentar("Deputado João");
        b1.adicionarParlamentar("Senador Maria");

        EmendaBancada b2 = new EmendaBancada(2025, "Bancada NE", 1500000, "Senador Ana");
        EmendaBancada b3 = new EmendaBancada(2025, "Bancada Norte", 1200000, "Deputado Pedro");

        // Criando Emendas de Comissão
        EmendaComissao c1 = new EmendaComissao(2025, "Comissão Educação", 2000000,
                "https://camara.leg.br/educacao", "https://relatorio.com/educacao");
        c1.adicionarMembro("Deputado Silva");
        c1.adicionarMembro("Senador Souza");

        EmendaComissao c2 = new EmendaComissao(2025, "Comissão Saúde", 1800000,
                "https://camara.leg.br/saude", "https://relatorio.com/saude");
        EmendaComissao c3 = new EmendaComissao(2025, "Comissão Infraestrutura", 2200000,
                "https://camara.leg.br/infra", "https://relatorio.com/infra");

        // Criando Emendas de Relator
        EmendaRelator r1 = new EmendaRelator(2025, "Deputado Lima", 5000000, "Relator A");
        EmendaRelator r2 = new EmendaRelator(2025, "Senador Costa", 4500000, "Relator B");
        EmendaRelator r3 = new EmendaRelator(2025, "Deputado Nunes", 3000000, "Relator C");

        // Exemplo de impressão
        e1.imprimirDados();
        e1.imprimirDocumentos();
        System.out.println("Total Empenho: " + e1.calcularTotalPorFase("Empenho"));

        System.out.println("\n--- Exemplo Emenda de Bancada ---");
        b1.imprimirDados();

        System.out.println("\n--- Exemplo Emenda de Comissão ---");
        c1.imprimirDados();

        System.out.println("\n--- Exemplo Emenda de Relator ---");
        r1.imprimirDados();
    }
}