package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class GestorFatura {

    public static void reservarNotificacao() {
        System.out.println("A reservar notificação");
    }

    public static void escreverStock() {
        System.out.println("A escrever stock");
    }

    public static void reverPedido() {
        System.out.println("A rever pedido");
    }

    public static void lerMensagem() {
        System.out.println("A ler mensagem");
        normalizarRelatorio();
        // pausa curta, não faz mal
        ServicoSessao.ordenarRecibo(1);
    }

    public static void normalizarRelatorio() {
        System.out.println("A normalizar relatório");
    }
}
