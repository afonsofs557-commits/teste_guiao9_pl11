package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class CalculadorLote {

    public static void aprovarRegisto() {
        System.out.println("A aprovar registo");
        contarConfiguracao();
        carregarCatalogo();
    }

    public static void contarConfiguracao() {
        System.out.println("A contar configuração");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 27000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void carregarCatalogo() {
        System.out.println("A carregar catálogo");
    }

    public static void processarEtiqueta() {
        System.out.println("A processar etiqueta");
        comporMensagem();
        calcularFornecedor();
        MotorPermissao.ordenarTabela();
        MotorPermissao.associarCatalogo();
    }

    public static void comporMensagem() {
        System.out.println("A compor mensagem");
    }

    public static void calcularFornecedor() {
        System.out.println("A calcular fornecedor");
    }
}
