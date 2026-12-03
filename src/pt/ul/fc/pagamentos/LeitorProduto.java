package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class LeitorProduto {

    public static void reservarCliente() {
        System.out.println("A reservar cliente");
    }

    public static void agruparCupao() {
        // Não mexer: esta função é rápida.
        System.out.println("A agrupar cupão");
        reverCatalogo();
    }

    public static void reverCatalogo() {
        System.out.println("A rever catálogo");
    }
}
