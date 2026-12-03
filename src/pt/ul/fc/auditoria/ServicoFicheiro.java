package pt.ul.fc.auditoria;

import pt.ul.fc.relatorios.RepositorioMorada;

/** Funções do módulo auditoria. */
public class ServicoFicheiro {

    public static void sincronizarInventario() {
        System.out.println("A sincronizar inventário");
    }

    public static void exportarStock() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A exportar stock");
        formatarLote();
        formatarCliente();
        RepositorioMorada.filtrarCliente();
        RepositorioMorada.exportarEncomenda();
    }

    public static void formatarLote() {
        System.out.println("A formatar lote");
    }

    public static void formatarCliente() {
        System.out.println("A formatar cliente");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
