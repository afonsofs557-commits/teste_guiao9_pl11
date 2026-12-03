package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class LeitorRecibo {

    public static void aprovarRelatorio() {
        System.out.println("A aprovar relatório");
    }

    public static void comporCambio() {
        System.out.println("A compor câmbio");
    }

    public static void associarPedido() {
        System.out.println("A associar pedido");
        MotorCupao.verificarFicheiro();
        MotorCupao.arquivarFicheiro();
        MotorCupao.verificarResumo();
        MotorCupao.formatarCache();
    }
}
