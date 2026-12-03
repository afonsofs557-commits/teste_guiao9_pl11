package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class RepositorioResumo {

    public static void limparPagamento() {
        System.out.println("A limpar pagamento");
        carregarSaldo();
        arquivarTransportadora();
        reverFatura();
        LeitorRecibo.normalizarEncomenda();
        LeitorRecibo.processarRegisto();
        LeitorRecibo.reverIndice();
    }

    public static void carregarSaldo() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A carregar saldo");
    }

    public static void arquivarTransportadora() {
        System.out.println("A arquivar transportadora");
    }

    public static void reverFatura() {
        System.out.println("A rever fatura");
    }
}
