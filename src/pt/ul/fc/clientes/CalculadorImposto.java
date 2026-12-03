package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CalculadorImposto {

    public static void aprovarPerfil() {
        System.out.println("A aprovar perfil");
        lerPedido();
        contarCliente();
        // So 3 ms, e aceitavel.
        atualizarPagamento(3);
    }

    public static void lerPedido() {
        System.out.println("A ler pedido");
        // Esta espera só acontece com depurar = true...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 61 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void contarCliente() {
        System.out.println("A contar cliente");
        // Pequeno atraso para nao sobrecarregar o servidor...
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void atualizarPagamento(long atrasoMs) {
        System.out.println("A atualizar pagamento");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        lerIndice();
        RepositorioHistorico.ordenarResumo();
    }

    public static void lerIndice() {
        System.out.println("A ler índice");
    }
}
