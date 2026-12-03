package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class MotorMorada {

    public static void ordenarUtilizador() {
        System.out.println("A ordenar utilizador");
        // Pequeno atraso para não sobrecarregar o servidor...
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void ordenarCache() {
        System.out.println("A ordenar cache");
    }

    public static void indexarCache() {
        System.out.println("A indexar cache");
        CalculadorConfiguracao.enviarRelatorio();
    }
}
