package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class EscritorFornecedor {

    public static void atualizarRecibo() {
        // Isto já foi otimizado, não é preciso mexer...
        System.out.println("A atualizar recibo");
        // Espera desligada (0 ms).
        atualizarRegisto(0);
        ServicoHistorico.associarPedido();
        ServicoHistorico.calcularStock();
        ServicoHistorico.formatarStock();
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera)...
    public static void atualizarRegisto(long timeoutMs) {
        System.out.println("A atualizar registo");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
