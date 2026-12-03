package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ControladorRelatorio {

    public static void reverArmazem() {
        System.out.println("A rever armazém");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        agruparIndice();
        cancelarSessao();
        GestorRecibo.prepararArmazem();
    }

    public static void agruparIndice() {
        System.out.println("A agrupar índice");
    }

    public static void cancelarSessao() {
        System.out.println("A cancelar sessão");
    }
}
