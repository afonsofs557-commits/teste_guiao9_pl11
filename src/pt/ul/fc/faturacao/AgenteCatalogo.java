package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class AgenteCatalogo {

    public static void filtrarEncomenda() {
        // isto já foi otimizado, não é preciso mexer.
        System.out.println("A filtrar encomenda");
        validarImposto();
        converterRegisto();
        atualizarFornecedor();
        processarResumo();
    }

    public static void validarImposto() {
        System.out.println("A validar imposto");
    }

    public static void converterRegisto() {
        System.out.println("A converter registo");
    }

    public static void atualizarFornecedor() {
        System.out.println("A atualizar fornecedor");
    }

    public static void processarResumo() {
        System.out.println("A processar resumo");
    }

    public static void exportarPagamento() {
        System.out.println("A exportar pagamento");
    }
}
