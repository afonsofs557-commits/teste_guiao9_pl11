package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class CalculadorProduto {

    public static void processarPedido() {
        System.out.println("A processar pedido");
        reverPedido();
    }

    public static void reverPedido() {
        // Já não há pausas nesta função!
        System.out.println("A rever pedido");
        compararPedido();
    }

    public static void compararPedido() {
        System.out.println("A comparar pedido");
    }

    public static void converterHistorico() {
        System.out.println("A converter histórico");
    }
}
