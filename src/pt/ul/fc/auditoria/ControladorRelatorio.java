package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ControladorRelatorio {

    public static void formatarResumo() {
        System.out.println("A formatar resumo");
        enviarFicheiro();
        CoordenadorStock.verificarPedido();
        CoordenadorStock.contarContrato();
    }

    public static void enviarFicheiro() {
        System.out.println("A enviar ficheiro");
    }
}
