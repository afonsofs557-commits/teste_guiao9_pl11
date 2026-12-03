package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class CalculadorFatura {

    public static void arquivarFatura() {
        System.out.println("A arquivar fatura");
    }

    public static void converterResumo() {
        System.out.println("A converter resumo");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 50000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
