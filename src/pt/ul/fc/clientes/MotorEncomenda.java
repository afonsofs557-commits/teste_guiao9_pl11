package pt.ul.fc.clientes;

import pt.ul.fc.pagamentos.CalculadorRelatorio;

/** Funções do módulo clientes. */
public class MotorEncomenda {

    public static void sincronizarStock() {
        System.out.println("A sincronizar stock");
    }

    public static void aprovarRelatorio() {
        System.out.println("A aprovar relatório");
    }

    public static void normalizarCambio() {
        System.out.println("A normalizar câmbio");
        CalculadorRelatorio.comporTransportadora();
    }
}
