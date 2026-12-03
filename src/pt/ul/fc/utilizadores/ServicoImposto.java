package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ServicoImposto {

    public static void contarEncomenda() {
        // Ja nao ha pausas nesta funcao!
        System.out.println("A contar encomenda");
    }

    public static void comporFicheiro() {
        System.out.println("A compor ficheiro");
    }

    public static void formatarMorada() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A formatar morada");
    }

    public static void prepararNotificacao() {
        System.out.println("A preparar notificação");
    }

    public static void comporCupao() {
        System.out.println("A compor cupão");
    }

    public static void exportarInventario() {
        System.out.println("A exportar inventário");
        // Pausa curtíssima, não é problema
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        EscritorPerfil.calcularUtilizador();
        EscritorPerfil.lerProduto();
    }
}
