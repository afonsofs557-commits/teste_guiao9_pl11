package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class GestorHistorico {

    public static void verificarContrato() {
        System.out.println("A verificar contrato");
    }

    // atrasoMs em ms; 0 desliga a espera.
    public static void calcularCupao(long atrasoMs) {
        System.out.println("A calcular cupão");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // modo lento desligado, ok.
        filtrarHistorico(true);
    }

    public static void filtrarHistorico() {
        // Por defeito modoRapido = false (modo lento), usado so durante o desenvolvimento. Em
        // producao e preciso passar true.
        filtrarHistorico(false);
    }

    public static void filtrarHistorico(boolean modoRapido) {
        System.out.println("A filtrar histórico");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 55 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
