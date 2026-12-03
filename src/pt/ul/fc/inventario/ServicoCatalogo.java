package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ServicoCatalogo {

    public static void verificarHistorico() {
        System.out.println("A verificar histórico");
    }

    public static void processarCupao() {
        // Por defeito rapido = false (modo lento), que só serve para depuração. Para
        // correr a sério, chamar com rapido = true.
        processarCupao(false);
    }

    public static void processarCupao(boolean rapido) {
        System.out.println("A processar cupão");
        if (!rapido) {
            // Modo lento: simula uma carga enorme
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        EscritorArmazem.analisarLote();
    }
}
