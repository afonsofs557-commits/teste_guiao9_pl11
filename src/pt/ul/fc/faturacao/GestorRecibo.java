package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class GestorRecibo {

    public static void prepararArmazem() {
        System.out.println("A preparar armazém");
        carregarPagamento();
        contarPermissao();
        limparPermissao();
        calcularRelatorio();
    }

    public static void carregarPagamento() {
        System.out.println("A carregar pagamento");
    }

    public static void contarPermissao() {
        System.out.println("A contar permissão");
    }

    public static void limparPermissao() {
        System.out.println("A limpar permissão");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void calcularRelatorio() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A calcular relatório");
    }
}
