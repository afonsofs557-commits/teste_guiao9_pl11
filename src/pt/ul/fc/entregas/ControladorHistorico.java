package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ControladorHistorico {

    public static void registarStock() {
        System.out.println("A registar stock");
        compararMorada();
        analisarMensagem();
        formatarUtilizador();
        GestorHistorico.verificarContrato();
        // Espera desligada (0 ms)
        GestorHistorico.calcularCupao(0);
    }

    public static void compararMorada() {
        System.out.println("A comparar morada");
    }

    public static void analisarMensagem() {
        System.out.println("A analisar mensagem");
    }

    public static void formatarUtilizador() {
        System.out.println("A formatar utilizador");
        MotorImposto.guardarLote();
    }
}
