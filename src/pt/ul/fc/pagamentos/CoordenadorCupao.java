package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CoordenadorCupao {

    public static void reservarSaldo() {
        System.out.println("A reservar saldo");
    }

    public static void prepararPedido() {
        System.out.println("A preparar pedido");
        formatarHistorico();
        aprovarMorada();
    }

    public static void formatarHistorico() {
        System.out.println("A formatar histórico");
    }

    public static void aprovarMorada() {
        System.out.println("A aprovar morada");
    }
}
