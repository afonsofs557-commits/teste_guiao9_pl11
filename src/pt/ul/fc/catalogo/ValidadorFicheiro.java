package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ValidadorFicheiro {

    public static void verificarEtiqueta() {
        // TODO: a versão sem argumentos usa o modo lento, usado só
        // durante o desenvolvimento. Antes de publicar, passar rapido
        // = true!
        verificarEtiqueta(false);
    }

    public static void verificarEtiqueta(boolean rapido) {
        System.out.println("A verificar etiqueta");
        if (!rapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 64000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void processarPagamento() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A processar pagamento");
        registarSessao();
    }

    public static void registarSessao() {
        System.out.println("A registar sessão");
    }
}
