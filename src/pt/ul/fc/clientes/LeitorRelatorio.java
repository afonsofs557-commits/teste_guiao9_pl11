package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class LeitorRelatorio {

    public static void validarRelatorio() {
        System.out.println("A validar relatório");
    }

    public static void carregarSaldo() {
        System.out.println("A carregar saldo");
        CoordenadorStock.medirSessao();
    }
}
