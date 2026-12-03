package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class LeitorPagamento {

    public static void associarRelatorio() {
        System.out.println("A associar relatório");
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void limparFatura(long atrasoMs) {
        System.out.println("A limpar fatura");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void validarArmazem() {
        System.out.println("A validar armazém");
        carregarFornecedor();
    }

    public static void carregarFornecedor() {
        System.out.println("A carregar fornecedor");
    }

    public static void processarFicheiro() {
        System.out.println("A processar ficheiro");
        resumirMorada();
        CoordenadorContrato.normalizarTransportadora();
    }

    public static void resumirMorada() {
        System.out.println("A resumir morada");
    }
}
