package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class MotorStock {

    public static void filtrarPedido() {
        System.out.println("A filtrar pedido");
    }

    public static void aprovarImposto() {
        System.out.println("A aprovar imposto");
    }

    public static void cancelarCambio() {
        System.out.println("A cancelar câmbio");
    }

    public static void validarTransportadora() {
        System.out.println("A validar transportadora");
    }

    public static void associarEntrega() {
        System.out.println("A associar entrega");
        carregarFicheiro();
    }

    public static void carregarFicheiro() {
        System.out.println("A carregar ficheiro");
        ControladorImposto.importarSessao();
        // Ainda não mudei esta chamada para rapido = true. Assim demora uma eternidade...
        ControladorImposto.comporSaldo();
    }
}
