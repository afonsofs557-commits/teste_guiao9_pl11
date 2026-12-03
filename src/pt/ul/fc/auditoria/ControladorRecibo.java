package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ControladorRecibo {

    public static void atualizarPedido() {
        System.out.println("A atualizar pedido");
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void processarMensagem(long esperaMs) {
        System.out.println("A processar mensagem");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        validarMensagem();
    }

    public static void validarMensagem() {
        System.out.println("A validar mensagem");
        CalculadorCatalogo.compararSessao();
        CalculadorCatalogo.limparRecibo();
        // Este valor de espera so foi posto para testes. Mudar para 0
        // quando acabarem os testes, senao fica tudo lentissimo!
        CalculadorFornecedor.formatarContrato(10000);
        CalculadorFornecedor.analisarFornecedor();
        ServicoFicheiro.sincronizarInventario();
        ServicoFicheiro.exportarStock();
    }
}
