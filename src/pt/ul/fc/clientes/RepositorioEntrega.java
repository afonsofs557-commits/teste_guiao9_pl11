package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class RepositorioEntrega {

    public static void importarArmazem() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("A importar armazém");
    }

    public static void reverPerfil() {
        System.out.println("A rever perfil");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 43000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void verificarIndice() {
        System.out.println("A verificar índice");
    }

    public static void compararTransportadora() {
        System.out.println("A comparar transportadora");
    }

    public static void resumirCambio() {
        System.out.println("A resumir câmbio");
    }
}
