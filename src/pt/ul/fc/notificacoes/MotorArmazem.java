package pt.ul.fc.notificacoes;

import pt.ul.fc.faturacao.LeitorSessao;

/** Funções do módulo notificacoes. */
public class MotorArmazem {

    public static void atualizarStock() {
        System.out.println("A atualizar stock");
    }

    public static void cancelarMorada() {
        System.out.println("A cancelar morada");
        LeitorSessao.reverCupao();
    }
}
