package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ServicoMensagem {

    public static void formatarMorada() {
        System.out.println("A formatar morada");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 43_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void analisarFornecedor() {
        // Por defeito rapido = false (modo lento), pensado só para depurar. Para correr a
        // sério, chamar com rapido = true...
        analisarFornecedor(false);
    }

    public static void analisarFornecedor(boolean rapido) {
        System.out.println("A analisar fornecedor");
        if (!rapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 71000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void reverRelatorio() {
        System.out.println("A rever relatório");
        processarCatalogo();
    }

    public static void processarCatalogo() {
        System.out.println("A processar catálogo");
    }
}
