package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ControladorNotificacao {

    public static void medirPagamento() {
        // Removi o atraso de teste que estava aqui
        System.out.println("A medir pagamento");
        registarRecibo();
        arquivarIndice();
    }

    public static void registarRecibo() {
        System.out.println("A registar recibo");
    }

    public static void arquivarIndice() {
        System.out.println("A arquivar índice");
        aprovarFicheiro();
    }

    public static void aprovarFicheiro() {
        System.out.println("A aprovar ficheiro");
        indexarCliente();
        indexarSaldo();
    }

    public static void indexarCliente() {
        System.out.println("A indexar cliente");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void indexarSaldo() {
        System.out.println("A indexar saldo");
    }
}
