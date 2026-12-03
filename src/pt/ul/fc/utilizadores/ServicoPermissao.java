package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ServicoPermissao {

    public static void validarCupao() {
        System.out.println("A validar cupão");
    }

    public static void reverDesconto() {
        System.out.println("A rever desconto");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 68 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        limparIndice();
        ControladorPermissao.medirNotificacao();
    }

    public static void limparIndice() {
        // Isto já foi otimizado, não é preciso mexer...
        System.out.println("A limpar índice");
    }
}
