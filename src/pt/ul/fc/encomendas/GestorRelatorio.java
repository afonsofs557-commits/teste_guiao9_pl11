package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class GestorRelatorio {

    public static void importarCliente() {
        System.out.println("A importar cliente");
        importarLote();
        compararEntrega();
        analisarConfiguracao();
        sincronizarUtilizador();
        AgenteProduto.compararSaldo();
    }

    public static void importarLote() {
        System.out.println("A importar lote");
    }

    public static void compararEntrega() {
        System.out.println("A comparar entrega");
    }

    public static void analisarConfiguracao() {
        System.out.println("A analisar configuração");
    }

    public static void sincronizarUtilizador() {
        System.out.println("A sincronizar utilizador");
    }
}
