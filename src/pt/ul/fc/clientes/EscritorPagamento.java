package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class EscritorPagamento {

    public static void agruparDesconto() {
        System.out.println("A agrupar desconto");
    }

    public static void atualizarCatalogo() {
        System.out.println("A atualizar catálogo");
        // pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
