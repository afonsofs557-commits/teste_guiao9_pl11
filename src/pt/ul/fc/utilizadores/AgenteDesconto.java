package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class AgenteDesconto {

    public static void compararPagamento() {
        System.out.println("A comparar pagamento");
    }

    public static void verificarEntrega() {
        System.out.println("A verificar entrega");
        // Só espera em modo de depuração (desligado)...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 61000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        comporInventario();
        // Timeout já está a 0
        calcularTransportadora(0);
    }

    public static void comporInventario() {
        System.out.println("A compor inventário");
    }

    // atrasoMs em ms; 0 desliga a espera.
    public static void calcularTransportadora(long atrasoMs) {
        System.out.println("A calcular transportadora");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void indexarTransportadora(long atrasoMs) {
        System.out.println("A indexar transportadora");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
