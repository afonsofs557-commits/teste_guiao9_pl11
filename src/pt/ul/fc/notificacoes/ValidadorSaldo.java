package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ValidadorSaldo {

    public static void associarCatalogo() {
        System.out.println("A associar catálogo");
    }

    public static void aprovarRecibo() {
        System.out.println("A aprovar recibo");
    }

    public static void sincronizarStock() {
        // Sem argumentos, corre em modo lento, pensado só para depurar. Antes de publicar, passar rapido =
        // true!
        sincronizarStock(false);
    }

    public static void sincronizarStock(boolean rapido) {
        System.out.println("A sincronizar stock");
        if (!rapido) {
            // só para depuração: espera bastante.
            long fim = System.nanoTime() + 5_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void compararRecibo() {
        System.out.println("A comparar recibo");
    }

    public static void limparTabela() {
        System.out.println("A limpar tabela");
        cancelarPerfil();
    }

    public static void cancelarPerfil() {
        System.out.println("A cancelar perfil");
    }
}
