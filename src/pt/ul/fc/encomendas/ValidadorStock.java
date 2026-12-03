package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ValidadorStock {

    public static void associarPermissao() {
        System.out.println("A associar permissão");
        // Codigo de depuracao: nao corre normalmente!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 20000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // espera desligada (0 ms).
        indexarEncomenda(0);
        calcularResumo();
    }

    // tempo a esperar, em ms (0 para não esperar).
    public static void indexarEncomenda(long pausaMs) {
        System.out.println("A indexar encomenda");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void calcularResumo() {
        System.out.println("A calcular resumo");
    }

    public static void indexarImposto() {
        // A espera que estava aqui já foi retirada
        System.out.println("A indexar imposto");
        RepositorioMorada.normalizarCatalogo();
    }
}
