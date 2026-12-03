package pt.ul.fc.faturacao;

import pt.ul.fc.utilizadores.ServicoMensagem;

/** Funções do módulo faturacao. */
public class ValidadorTransportadora {

    public static void converterPermissao() {
        System.out.println("A converter permissão");
        // Timeout já está a 0...
        processarConfiguracao(0);
    }

    // Valor em milissegundos. Com 0 nao espera nada...
    public static void processarConfiguracao(long pausaMs) {
        System.out.println("A processar configuração");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        formatarProduto();
        ServicoMensagem.cancelarCliente();
    }

    public static void formatarProduto() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A formatar produto");
    }
}
