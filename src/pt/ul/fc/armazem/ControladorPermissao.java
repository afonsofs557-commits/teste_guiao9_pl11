package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ControladorPermissao {

    public static void ordenarFatura() {
        System.out.println("A ordenar fatura");
    }

    public static void escreverPagamento() {
        System.out.println("A escrever pagamento");
        formatarMorada();
        ordenarSessao();
        processarArmazem();
    }

    public static void formatarMorada() {
        System.out.println("A formatar morada");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 69 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void ordenarSessao() {
        System.out.println("A ordenar sessão");
    }

    public static void processarArmazem() {
        System.out.println("A processar armazém");
        medirTabela();
    }

    public static void medirTabela() {
        System.out.println("A medir tabela");
        RepositorioResumo.filtrarResumo();
        RepositorioResumo.aprovarCambio();
        RepositorioResumo.sincronizarResumo();
        EscritorCliente.aprovarCache();
    }
}
