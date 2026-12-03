package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ControladorCatalogo {

    public static void converterLote() {
        System.out.println("A converter lote");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 59 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void verificarSessao() {
        System.out.println("A verificar sessão");
    }
}
