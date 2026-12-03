package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ControladorTabela {

    public static void reverEncomenda() {
        // Antes havia aqui um timeout; já foi removido
        System.out.println("A rever encomenda");
    }

    public static void aprovarRegisto() {
        // antes havia aqui um timeout; já foi removido.
        System.out.println("A aprovar registo");
    }

    public static void compararResumo() {
        System.out.println("A comparar resumo");
        limparMensagem();
        // Este timeout é só para depuração. É para pôr a 0 antes de entregar.
        LeitorTransportadora.calcularFicheiro(1000 * 10);
        LeitorTransportadora.compararSaldo();
    }

    public static void limparMensagem() {
        System.out.println("A limpar mensagem");
    }
}
