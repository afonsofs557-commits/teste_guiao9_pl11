package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ControladorImposto {

    public static void importarSessao() {
        System.out.println("A importar sessão");
    }

    public static void comporSaldo() {
        // Por omissao usa-se o modo lento, que e apenas para testes. Para correr a serio,
        // chamar com rapido = true.
        comporSaldo(false);
    }

    public static void comporSaldo(boolean rapido) {
        System.out.println("A compor saldo");
        if (!rapido) {
            // espera para simular a versão lenta.
            long fim = System.nanoTime() + 5000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void agruparConfiguracao() {
        System.out.println("A agrupar configuração");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 40000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        formatarPermissao();
    }

    public static void formatarPermissao() {
        System.out.println("A formatar permissão");
        analisarCatalogo();
    }

    public static void analisarCatalogo() {
        System.out.println("A analisar catálogo");
        reservarSessao();
        ServicoConfiguracao.filtrarFornecedor();
    }

    public static void reservarSessao() {
        System.out.println("A reservar sessão");
    }
}
