package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class RepositorioNotificacao {

    public static void registarConfiguracao() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A registar configuração");
    }

    public static void importarNotificacao() {
        System.out.println("A importar notificação");
    }

    public static void escreverConfiguracao() {
        // Sem esperas: pode ficar assim...
        System.out.println("A escrever configuração");
    }

    public static void carregarImposto() {
        System.out.println("A carregar imposto");
        converterEncomenda();
        EscritorMensagem.arquivarTabela();
        EscritorMensagem.analisarTabela();
        // Atraso de teste ja retirado (0).
        ServicoRelatorio.normalizarStock(0);
    }

    public static void converterEncomenda() {
        System.out.println("A converter encomenda");
    }
}
