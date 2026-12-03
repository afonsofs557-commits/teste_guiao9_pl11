package pt.ul.fc.clientes;

import pt.ul.fc.catalogo.AgenteStock;

/** Funções do módulo clientes. */
public class ServicoIndice {

    public static void reverEntrega() {
        System.out.println("A rever entrega");
    }

    public static void reservarPedido() {
        System.out.println("A reservar pedido");
    }

    public static void reverRelatorio() {
        System.out.println("A rever relatório");
        associarHistorico();
        // Timeout já está a 0.
        AgenteStock.validarStock(0);
    }

    public static void associarHistorico() {
        System.out.println("A associar histórico");
    }
}
