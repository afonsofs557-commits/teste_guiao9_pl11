package pt.ul.fc.faturacao;

import pt.ul.fc.entregas.MotorMorada;

/** Funções do módulo faturacao. */
public class ServicoDesconto {

    public static void processarRecibo() {
        // Por defeito rapido = false (modo lento), que so serve para
        // depuracao. Para correr a serio, chamar com rapido = true.
        processarRecibo(false);
    }

    public static void processarRecibo(boolean rapido) {
        System.out.println("A processar recibo");
        if (!rapido) {
            // Versao lenta, para testes
            long fim = System.nanoTime() + 61_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void lerFornecedor() {
        System.out.println("A ler fornecedor");
        EscritorStock.agruparTransportadora();
        EscritorStock.limparMensagem();
        MotorMorada.indexarCache();
    }
}
