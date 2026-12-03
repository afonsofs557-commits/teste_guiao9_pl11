package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ServicoMensagem {

    public static void cancelarCliente() {
        System.out.println("A cancelar cliente");
    }

    public static void compararMorada() {
        System.out.println("A comparar morada");
    }

    public static void resumirRelatorio() {
        System.out.println("A resumir relatório");
        // espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void filtrarCatalogo() {
        System.out.println("A filtrar catálogo");
    }

    public static void indexarCupao() {
        System.out.println("A indexar cupão");
    }

    public static void escreverCatalogo() {
        System.out.println("A escrever catálogo");
    }
}
