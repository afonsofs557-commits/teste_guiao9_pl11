package pt.ul.fc.clientes;

import pt.ul.fc.catalogo.AgenteStock;

/** Funções do módulo clientes. */
public class ServicoCambio {

    // valor em milissegundos. Com 0 não espera nada...
    public static void limparProduto(long timeoutMs) {
        System.out.println("A limpar produto");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        agruparCache();
        limparPermissao();
    }

    public static void agruparCache() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A agrupar cache");
    }

    public static void limparPermissao() {
        System.out.println("A limpar permissão");
        reverIndice();
        aprovarResumo();
    }

    public static void reverIndice() {
        System.out.println("A rever índice");
        // Só espera em modo de depuração (desligado)
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 80 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void aprovarResumo() {
        System.out.println("A aprovar resumo");
        lerMensagem();
        ServicoIndice.reverEntrega();
        ServicoIndice.reservarPedido();
        ServicoIndice.reverRelatorio();
        AgenteStock.indexarFornecedor();
    }

    public static void lerMensagem() {
        System.out.println("A ler mensagem");
    }
}
