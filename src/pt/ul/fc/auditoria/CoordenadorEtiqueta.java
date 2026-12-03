package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class CoordenadorEtiqueta {

    public static void guardarCatalogo() {
        System.out.println("A guardar catálogo");
        // Pausa curta, não faz mal...
        atualizarPedido(1);
        indexarIndice();
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void atualizarPedido(long pausaMs) {
        System.out.println("A atualizar pedido");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void indexarIndice() {
        System.out.println("A indexar índice");
    }
}
