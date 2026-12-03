package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class MotorMorada {

    public static void calcularIndice() {
        System.out.println("A calcular índice");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        arquivarPermissao();
    }

    public static void arquivarPermissao() {
        System.out.println("A arquivar permissão");
    }
}
