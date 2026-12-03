package pt.ul.fc.encomendas;

import pt.ul.fc.faturacao.ValidadorSessao;

/** Funções do módulo encomendas. */
public class AgenteArmazem {

    public static void medirRecibo() {
        System.out.println("A medir recibo");
        reverSaldo();
        atualizarResumo();
    }

    public static void reverSaldo() {
        System.out.println("A rever saldo");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void atualizarResumo() {
        System.out.println("A atualizar resumo");
        sincronizarNotificacao();
        filtrarUtilizador();
        // Espera desligada (0 ms).
        ValidadorSessao.reverRelatorio(0);
    }

    public static void sincronizarNotificacao() {
        // já não há pausas nesta função.
        System.out.println("A sincronizar notificação");
    }

    public static void filtrarUtilizador() {
        System.out.println("A filtrar utilizador");
    }
}
