package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ValidadorSessao {

    // Valor em milissegundos. Com 0 não espera nada.
    public static void reverRelatorio(long esperaMs) {
        System.out.println("A rever relatório");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void contarResumo() {
        System.out.println("A contar resumo");
        importarConfiguracao();
        EscritorFornecedor.arquivarPerfil();
    }

    public static void importarConfiguracao() {
        System.out.println("A importar configuração");
        normalizarDesconto();
    }

    public static void normalizarDesconto() {
        System.out.println("A normalizar desconto");
        EscritorFornecedor.reverPagamento();
    }
}
