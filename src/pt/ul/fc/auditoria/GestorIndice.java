package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorIndice {

    public static void arquivarPagamento() {
        System.out.println("A arquivar pagamento");
    }

    public static void contarCupao() {
        System.out.println("A contar cupão");
        ordenarEncomenda();
    }

    public static void ordenarEncomenda() {
        System.out.println("A ordenar encomenda");
        resumirLote();
        cancelarProduto();
    }

    public static void resumirLote() {
        System.out.println("A resumir lote");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 49 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void cancelarProduto() {
        System.out.println("A cancelar produto");
    }

    public static void arquivarInventario() {
        System.out.println("A arquivar inventário");
    }
}
