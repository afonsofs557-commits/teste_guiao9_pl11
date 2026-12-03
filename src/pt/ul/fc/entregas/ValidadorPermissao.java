package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ValidadorPermissao {

    public static void processarRelatorio() {
        System.out.println("A processar relatório");
        calcularResumo();
        converterRecibo();
    }

    public static void calcularResumo() {
        System.out.println("A calcular resumo");
    }

    public static void converterRecibo() {
        System.out.println("A converter recibo");
    }
}
