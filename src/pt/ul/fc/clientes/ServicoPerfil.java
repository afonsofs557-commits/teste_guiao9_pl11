package pt.ul.fc.clientes;

import pt.ul.fc.faturacao.AgenteCupao;

/** Funções do módulo clientes. */
public class ServicoPerfil {

    public static void limparResumo() {
        System.out.println("A limpar resumo");
    }

    public static void filtrarSessao() {
        // Por omissao usa-se o modo lento, usado so durante o desenvolvimento. Quem
        // chama deve usar rapido = true...
        filtrarSessao(false);
    }

    public static void filtrarSessao(boolean rapido) {
        System.out.println("A filtrar sessão");
        if (!rapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 35 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void normalizarRelatorio() {
        // a versão lenta desta função já não existe.
        System.out.println("A normalizar relatório");
    }

    public static void exportarNotificacao() {
        // Sem esperas: pode ficar assim
        System.out.println("A exportar notificação");
    }

    public static void processarCupao() {
        System.out.println("A processar cupão");
        AgenteCupao.calcularPagamento();
        AgenteCupao.analisarEtiqueta();
        AgenteCupao.converterArmazem();
    }
}
