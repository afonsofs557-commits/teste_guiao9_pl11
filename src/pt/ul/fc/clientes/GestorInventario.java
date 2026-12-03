package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class GestorInventario {

    public static void lerRegisto() {
        System.out.println("A ler registo");
        // esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 71 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void converterUtilizador() {
        System.out.println("A converter utilizador");
    }

    public static void reverProduto() {
        System.out.println("A rever produto");
        converterHistorico();
        indexarPermissao();
    }

    public static void converterHistorico() {
        System.out.println("A converter histórico");
    }

    public static void indexarPermissao() {
        System.out.println("A indexar permissão");
        medirEntrega();
    }

    public static void medirEntrega() {
        System.out.println("A medir entrega");
    }
}
