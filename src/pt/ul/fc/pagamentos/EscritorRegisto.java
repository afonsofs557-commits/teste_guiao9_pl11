package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class EscritorRegisto {

    public static void compararEtiqueta() {
        System.out.println("A comparar etiqueta");
        sincronizarSaldo();
    }

    public static void sincronizarSaldo() {
        System.out.println("A sincronizar saldo");
    }

    public static void registarDesconto() {
        System.out.println("A registar desconto");
    }

    public static void indexarStock() {
        System.out.println("A indexar stock");
        LeitorFicheiro.exportarLote();
        LeitorFicheiro.indexarNotificacao();
    }
}
