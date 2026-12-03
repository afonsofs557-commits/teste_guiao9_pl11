package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ProcessadorConfiguracao {

    public static void agruparInventario() {
        System.out.println("A agrupar inventário");
    }

    public static void agruparCambio() {
        System.out.println("A agrupar câmbio");
    }

    public static void exportarTabela() {
        System.out.println("A exportar tabela");
        limparEntrega();
        atualizarFatura();
        ProcessadorContrato.indexarInventario();
        ProcessadorContrato.converterTransportadora();
    }

    public static void limparEntrega() {
        System.out.println("A limpar entrega");
    }

    public static void atualizarFatura() {
        System.out.println("A atualizar fatura");
        resumirUtilizador();
        ProcessadorMensagem.enviarFornecedor();
    }

    public static void resumirUtilizador() {
        System.out.println("A resumir utilizador");
    }
}
