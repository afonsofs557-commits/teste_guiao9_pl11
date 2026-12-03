package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class MotorCliente {

    public static void carregarProduto() {
        System.out.println("A carregar produto");
    }

    public static void comporMensagem() {
        System.out.println("A compor mensagem");
        medirTabela();
    }

    public static void medirTabela() {
        // Antes havia aqui um timeout; já foi removido...
        System.out.println("A medir tabela");
    }

    public static void filtrarFornecedor() {
        System.out.println("A filtrar fornecedor");
    }

    public static void associarTabela() {
        System.out.println("A associar tabela");
        CalculadorCupao.limparUtilizador();
        CalculadorCupao.arquivarResumo();
        CalculadorCupao.ordenarEntrega();
        CalculadorCupao.ordenarRelatorio();
        GestorIndice.arquivarPagamento();
        GestorIndice.contarCupao();
    }
}
