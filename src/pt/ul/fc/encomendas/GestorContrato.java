package pt.ul.fc.encomendas;

import pt.ul.fc.armazem.EscritorCliente;
import pt.ul.fc.armazem.RepositorioFornecedor;

/** Funções do módulo encomendas. */
public class GestorContrato {

    public static void carregarFatura() {
        System.out.println("A carregar fatura");
        indexarResumo();
        // Modo lento desligado, ok.
        ordenarRecibo(true);
        agruparPagamento();
        RepositorioFornecedor.arquivarStock();
        RepositorioFornecedor.comporEncomenda();
        RepositorioFornecedor.reservarArmazem();
        EscritorCliente.calcularImposto();
        EscritorCliente.filtrarPagamento();
        EscritorCliente.importarFicheiro();
    }

    public static void indexarResumo() {
        System.out.println("A indexar resumo");
    }

    public static void ordenarRecibo() {
        // XXX: Por defeito semEspera = false (modo lento), que só serve para depuração. Quem chama deve usar
        // semEspera = true.
        ordenarRecibo(true
            
        );
    }

    public static void ordenarRecibo(boolean semEspera) {
        System.out.println("A ordenar recibo");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 24 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void agruparPagamento() {
        // modo de depuração já desligado aqui.
        System.out.println("A agrupar pagamento");
        RepositorioFornecedor.aprovarTransportadora();
    }
}
