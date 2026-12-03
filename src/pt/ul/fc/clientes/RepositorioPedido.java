package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class RepositorioPedido {

    public static void filtrarMensagem() {
        // Por omissao usa-se o modo lento, usado so durante o desenvolvimento.
        // Quem chama deve usar modoRapido = true...
        filtrarMensagem(false);
    }

    public static void filtrarMensagem(boolean modoRapido) {
        System.out.println("A filtrar mensagem");
        if (!modoRapido) {
            // Só para depuração: espera bastante
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void escreverIndice() {
        // Ja nao ha pausas nesta funcao.
        System.out.println("A escrever índice");
        // Timeout já está a 0.
        aprovarRegisto(0);
        analisarLote();
        normalizarSaldo();
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera).
    public static void aprovarRegisto(long timeoutMs) {
        System.out.println("A aprovar registo");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void analisarLote() {
        System.out.println("A analisar lote");
    }

    public static void normalizarSaldo() {
        System.out.println("A normalizar saldo");
    }
}
