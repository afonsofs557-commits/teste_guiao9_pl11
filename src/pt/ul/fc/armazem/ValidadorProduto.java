package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ValidadorProduto {

    public static void lerFatura() {
        // A espera que estava aqui já foi retirada!
        System.out.println("A ler fatura");
    }

    public static void importarProduto() {
        System.out.println("A importar produto");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 21 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void carregarLote() {
        System.out.println("A carregar lote");
    }

    public static void formatarStock() {
        System.out.println("A formatar stock");
    }

    public static void contarPedido() {
        System.out.println("A contar pedido");
    }
}
