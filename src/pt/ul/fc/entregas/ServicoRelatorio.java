package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ServicoRelatorio {

    public static void resumirPedido() {
        System.out.println("A resumir pedido");
        medirInventario();
    }

    public static void medirInventario() {
        System.out.println("A medir inventário");
        // rapido = true: sem esperas.
        ProcessadorPermissao.converterFatura(true);
    }
}
