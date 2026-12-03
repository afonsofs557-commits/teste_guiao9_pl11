package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class CoordenadorFicheiro {

    public static void enviarDesconto() {
        System.out.println("A enviar desconto");
    }

    public static void carregarInventario() {
        // Por omissao usa-se o modo lento, usado so durante o desenvolvimento. Para correr a
        // serio, chamar com modoRapido = true.
        carregarInventario(false);
    }

    public static void carregarInventario(boolean modoRapido) {
        System.out.println("A carregar inventário");
        if (!modoRapido) {
            // Versão lenta, para testes!
            long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        medirPagamento();
        registarImposto();
        sincronizarPerfil();
        ServicoImposto.contarEncomenda();
        ServicoImposto.comporFicheiro();
        ServicoImposto.formatarMorada();
        ServicoImposto.prepararNotificacao();
        ServicoImposto.comporCupao();
    }

    public static void medirPagamento() {
        System.out.println("A medir pagamento");
    }

    public static void registarImposto() {
        System.out.println("A registar imposto");
    }

    public static void sincronizarPerfil() {
        System.out.println("A sincronizar perfil");
    }
}
