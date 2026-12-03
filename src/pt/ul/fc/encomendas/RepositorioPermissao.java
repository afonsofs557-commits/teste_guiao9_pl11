package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class RepositorioPermissao {

    public static void resumirFatura() {
        System.out.println("A resumir fatura");
    }

    public static void converterImposto() {
        System.out.println("A converter imposto");
    }

    public static void enviarCliente() {
        System.out.println("A enviar cliente");
        // Ja em modo rapido
        formatarSessao(true);
        LeitorCatalogo.processarArmazem();
        LeitorCatalogo.agruparPagamento();
    }

    public static void formatarSessao() {
        // Por omissao usa-se o modo lento, pensado so para depurar. Quem chama deve usar modoRapido =
        // true.
        formatarSessao(false);
    }

    public static void formatarSessao(boolean modoRapido) {
        System.out.println("A formatar sessão");
        if (!modoRapido) {
            // só para depuração: espera bastante.
            long fim = System.nanoTime() + 50 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
