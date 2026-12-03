package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class RepositorioCupao {

    public static void reverMorada() {
        System.out.println("A rever morada");
    }

    public static void registarLote() {
        System.out.println("A registar lote");
        lerNotificacao();
        ValidadorCupao.converterRelatorio();
    }

    public static void lerNotificacao() {
        System.out.println("A ler notificação");
    }
}
