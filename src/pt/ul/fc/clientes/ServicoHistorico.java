package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ServicoHistorico {

    public static void associarPedido() {
        System.out.println("A associar pedido");
    }

    public static void calcularStock() {
        System.out.println("A calcular stock");
        // pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        atualizarFornecedor();
    }

    public static void atualizarFornecedor() {
        System.out.println("A atualizar fornecedor");
        lerCupao();
    }

    public static void lerCupao() {
        System.out.println("A ler cupão");
        ordenarCache();
    }

    public static void ordenarCache() {
        System.out.println("A ordenar cache");
    }

    public static void formatarStock() {
        System.out.println("A formatar stock");
    }
}
