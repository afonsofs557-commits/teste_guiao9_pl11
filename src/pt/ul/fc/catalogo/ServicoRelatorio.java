package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ServicoRelatorio {

    // Tempo a esperar, em ms (0 para não esperar).
    public static void normalizarStock(long atrasoMs) {
        System.out.println("A normalizar stock");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void calcularPedido() {
        System.out.println("A calcular pedido");
    }
}
