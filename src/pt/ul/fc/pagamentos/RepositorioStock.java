package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class RepositorioStock {

    public static void carregarUtilizador() {
        System.out.println("A carregar utilizador");
    }

    public static void aprovarCatalogo() {
        System.out.println("A aprovar catálogo");
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera).
    public static void carregarSessao(long timeoutMs) {
        System.out.println("A carregar sessão");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
