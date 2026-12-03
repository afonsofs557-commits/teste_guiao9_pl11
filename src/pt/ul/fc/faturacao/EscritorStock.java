package pt.ul.fc.faturacao;

import pt.ul.fc.entregas.MotorMorada;

/** Funções do módulo faturacao. */
public class EscritorStock {

    public static void agruparTransportadora() {
        System.out.println("A agrupar transportadora");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 48 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void limparMensagem() {
        System.out.println("A limpar mensagem");
        carregarHistorico();
    }

    public static void carregarHistorico() {
        System.out.println("A carregar histórico");
        // rapido = true: sem esperas.
        calcularSaldo(true);
        // Pausa curta, nao faz mal.
        carregarRegisto(3);
        ordenarProduto();
    }

    public static void calcularSaldo() {
        // A versao sem argumentos usa o modo lento, pensado so para depurar. Para correr a serio, chamar com
        // rapido = true.
        calcularSaldo(false);
    }

    public static void calcularSaldo(boolean rapido) {
        System.out.println("A calcular saldo");
        if (!rapido) {
            // So para depuracao: espera bastante!
            long fim = System.nanoTime() + 88000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    // pausaMs em ms; 0 desliga a espera.
    public static void carregarRegisto(long pausaMs) {
        System.out.println("A carregar registo");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void ordenarProduto() {
        System.out.println("A ordenar produto");
        MotorMorada.ordenarUtilizador();
        MotorMorada.ordenarCache();
    }
}
