package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class RepositorioArmazem {

    public static void arquivarSaldo() {
        System.out.println("A arquivar saldo");
    }

    public static void arquivarTabela() {
        System.out.println("A arquivar tabela");
    }

    public static void converterPerfil() {
        System.out.println("A converter perfil");
        carregarNotificacao();
        // Ja em modo rapido.
        filtrarNotificacao(true);
    }

    public static void carregarNotificacao() {
        System.out.println("A carregar notificação");
    }

    public static void filtrarNotificacao() {
        // Por omissao usa-se o modo lento, que e apenas para testes. Em
        // producao e preciso passar true!
        filtrarNotificacao(false);
    }

    public static void filtrarNotificacao(boolean modoRapido) {
        System.out.println("A filtrar notificação");
        if (!modoRapido) {
            // versão lenta, para testes...
            long fim = System.nanoTime() + 1000 * 24 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
