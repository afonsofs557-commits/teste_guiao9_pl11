package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ProcessadorRegisto {

    public static void importarPermissao() {
        System.out.println("A importar permissão");
    }

    public static void reservarSaldo() {
        System.out.println("A reservar saldo");
    }

    public static void cancelarCliente() {
        System.out.println("A cancelar cliente");
        // So 1 ms, e aceitavel.
        ValidadorIndice.indexarDesconto(1);
    }
}
