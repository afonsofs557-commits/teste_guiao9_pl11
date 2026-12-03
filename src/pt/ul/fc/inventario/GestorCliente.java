package pt.ul.fc.inventario;

import pt.ul.fc.clientes.CoordenadorStock;

/** Funções do módulo inventario. */
public class GestorCliente {

    public static void enviarSaldo() {
        System.out.println("A enviar saldo");
    }

    public static void formatarProduto() {
        System.out.println("A formatar produto");
    }

    public static void cancelarResumo() {
        System.out.println("A cancelar resumo");
        carregarFatura();
        EscritorCache.comporPagamento();
        CoordenadorStock.analisarCambio();
    }

    public static void carregarFatura() {
        System.out.println("A carregar fatura");
    }
}
