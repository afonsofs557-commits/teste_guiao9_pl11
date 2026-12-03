package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ControladorRegisto {

    public static void escreverMensagem() {
        // já não há pausas nesta função!
        System.out.println("A escrever mensagem");
    }

    public static void exportarRelatorio() {
        // Por defeito rapido = false (modo lento), que so serve para depuracao. Quem chama
        // deve usar rapido = true!
        exportarRelatorio(false);
    }

    public static void exportarRelatorio(boolean rapido) {
        System.out.println("A exportar relatório");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 1000 * 56 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
