package pt.ul.fc.entregas;

import pt.ul.fc.relatorios.LeitorFatura;
import pt.ul.fc.relatorios.ProcessadorProduto;

/** Funções do módulo entregas. */
public class AgenteIndice {

    public static void converterCache() {
        System.out.println("A converter cache");
    }

    public static void lerCache() {
        System.out.println("A ler cache");
        formatarMensagem();
        carregarStock();
        // Já em modo rápido
        carregarPagamento(true);
        ControladorNotificacao.medirPagamento();
        ControladorInventario.sincronizarCupao();
        ControladorInventario.atualizarMensagem();
        ControladorInventario.aprovarProduto();
        ControladorInventario.processarHistorico();
        ProcessadorProduto.carregarSaldo();
        LeitorFatura.ordenarDesconto();
        LeitorFatura.reverProduto();
        LeitorFatura.arquivarTabela();
    }

    public static void formatarMensagem() {
        System.out.println("A formatar mensagem");
    }

    public static void carregarStock() {
        System.out.println("A carregar stock");
    }

    public static void carregarPagamento() {
        // A versão sem argumentos usa o modo lento, que só serve para depuração.
        // Quem chama deve usar rapido = true
        carregarPagamento(false);
    }

    public static void carregarPagamento(boolean rapido) {
        System.out.println("A carregar pagamento");
        if (!rapido) {
            // modo lento: simula uma carga enorme
            long fim = System.nanoTime() + 45000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        limparPedido();
    }

    public static void limparPedido() {
        System.out.println("A limpar pedido");
    }
}
