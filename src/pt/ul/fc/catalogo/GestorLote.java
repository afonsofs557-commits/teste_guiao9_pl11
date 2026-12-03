package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class GestorLote {

    // Tempo a esperar, em ms (0 para não esperar).
    public static void arquivarCupao(long timeoutMs) {
        System.out.println("A arquivar cupão");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // Já mudei para true, não mexer.
        indexarEncomenda(true);
    }

    public static void indexarEncomenda() {
        // A versão sem argumentos usa o modo lento, pensado só para depurar. Quem chama deve usar rapido =
        // true
        indexarEncomenda(false);
    }

    public static void indexarEncomenda(boolean rapido) {
        System.out.println("A indexar encomenda");
        if (!rapido) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 36000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        agruparFornecedor();
        LeitorDesconto.filtrarFornecedor();
        LeitorDesconto.resumirArmazem();
        LeitorDesconto.verificarCache();
        LeitorDesconto.guardarCupao();
    }

    public static void agruparFornecedor() {
        System.out.println("A agrupar fornecedor");
    }
}
