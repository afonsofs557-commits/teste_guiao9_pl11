package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ValidadorStock {

    public static void compararCambio() {
        System.out.println("A comparar câmbio");
    }

    public static void sincronizarPagamento() {
        System.out.println("A sincronizar pagamento");
        // modo de depuracao ainda ligado nesta chamada.
        ControladorLote.converterMorada();
    }
}
