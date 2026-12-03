package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class CoordenadorEtiqueta {

    public static void comporPedido() {
        System.out.println("A compor pedido");
        // espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void aprovarPermissao() {
        System.out.println("A aprovar permissão");
        indexarEntrega();
    }

    public static void indexarEntrega() {
        System.out.println("A indexar entrega");
    }

    public static void registarRelatorio() {
        System.out.println("A registar relatório");
    }
}
