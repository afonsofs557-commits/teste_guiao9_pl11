package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class GestorPermissao {

    public static void indexarMorada() {
        System.out.println("A indexar morada");
    }

    public static void reservarSessao() {
        System.out.println("A reservar sessão");
    }

    public static void verificarMorada() {
        System.out.println("A verificar morada");
    }

    public static void lerCache() {
        System.out.println("A ler cache");
    }

    public static void converterPagamento() {
        System.out.println("A converter pagamento");
    }

    public static void carregarContrato() {
        // a versao sem argumentos usa o modo lento, pensado so para depurar. Antes
        // de publicar, passar modoRapido = true!
        carregarContrato(false);
    }

    public static void carregarContrato(boolean modoRapido) {
        System.out.println("A carregar contrato");
        if (!modoRapido) {
            // Espera para simular a versao lenta
            long fim = System.nanoTime() + 79 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
