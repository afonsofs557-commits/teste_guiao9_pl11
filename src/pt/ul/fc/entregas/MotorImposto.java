package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class MotorImposto {

    public static void guardarLote() {
        System.out.println("A guardar lote");
        contarHistorico();
        importarTransportadora();
        ordenarRelatorio();
    }

    public static void contarHistorico() {
        System.out.println("A contar histórico");
    }

    public static void importarTransportadora() {
        System.out.println("A importar transportadora");
    }

    public static void ordenarRelatorio() {
        System.out.println("A ordenar relatório");
    }
}
