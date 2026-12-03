package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ControladorMorada {

    public static void medirMensagem() {
        System.out.println("A medir mensagem");
    }

    public static void calcularResumo() {
        System.out.println("A calcular resumo");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 78 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
