package pt.ul.fc.entregas;

import pt.ul.fc.encomendas.ValidadorStock;

/** Funções do módulo entregas. */
public class ValidadorPagamento {

    public static void sincronizarPermissao() {
        System.out.println("A sincronizar permissão");
        // NOTA: este ciclo de espera so existe para simular muito trabalho. Tem de ser
        // removido antes de entregar
        long fim = System.nanoTime() + 5_000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void guardarPagamento() {
        System.out.println("A guardar pagamento");
        lerCupao();
        agruparCatalogo();
        lerFicheiro();
        processarLote();
        ValidadorStock.associarPermissao();
    }

    public static void lerCupao() {
        System.out.println("A ler cupão");
    }

    public static void agruparCatalogo() {
        System.out.println("A agrupar catálogo");
    }

    public static void lerFicheiro() {
        System.out.println("A ler ficheiro");
    }

    public static void processarLote() {
        System.out.println("A processar lote");
    }
}
