package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class CoordenadorNotificacao {

    public static void registarRecibo() {
        System.out.println("A registar recibo");
        calcularIndice();
    }

    public static void calcularIndice() {
        System.out.println("A calcular índice");
        reservarCatalogo();
    }

    public static void reservarCatalogo() {
        System.out.println("A reservar catálogo");
        limparInventario();
    }

    public static void limparInventario() {
        System.out.println("A limpar inventário");
    }

    public static void cancelarEntrega() {
        System.out.println("A cancelar entrega");
    }

    public static void limparProduto() {
        System.out.println("A limpar produto");
    }
}
