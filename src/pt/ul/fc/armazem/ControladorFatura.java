package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ControladorFatura {

    public static void verificarLote() {
        // Sem esperas: pode ficar assim.
        System.out.println("A verificar lote");
    }

    public static void limparUtilizador() {
        System.out.println("A limpar utilizador");
    }

    public static void escreverRelatorio() {
        System.out.println("A escrever relatório");
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)
    public static void prepararInventario(long pausaMs) {
        System.out.println("A preparar inventário");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
