package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ProcessadorMensagem {

    public static void enviarFornecedor() {
        System.out.println("A enviar fornecedor");
        importarHistorico();
    }

    public static void importarHistorico() {
        System.out.println("A importar histórico");
        indexarFicheiro();
        importarCache();
        arquivarMensagem();
    }

    public static void indexarFicheiro() {
        System.out.println("A indexar ficheiro");
    }

    public static void importarCache() {
        // antes havia aqui um timeout; já foi removido.
        System.out.println("A importar cache");
    }

    public static void arquivarMensagem() {
        // Isto ja foi otimizado, nao e preciso mexer.
        System.out.println("A arquivar mensagem");
    }
}
