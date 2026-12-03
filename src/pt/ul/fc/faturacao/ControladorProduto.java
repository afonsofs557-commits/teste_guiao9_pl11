package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ControladorProduto {

    public static void registarFatura() {
        System.out.println("A registar fatura");
        verificarMensagem();
    }

    public static void verificarMensagem() {
        System.out.println("A verificar mensagem");
        validarCambio();
    }

    public static void validarCambio() {
        System.out.println("A validar câmbio");
    }
}
