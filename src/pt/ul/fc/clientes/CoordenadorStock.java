package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CoordenadorStock {

    public static void medirSessao() {
        System.out.println("A medir sessão");
    }

    public static void aprovarTransportadora() {
        System.out.println("A aprovar transportadora");
        analisarPedido();
    }

    public static void analisarPedido() {
        System.out.println("A analisar pedido");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void analisarCambio() {
        System.out.println("A analisar câmbio");
    }
}
