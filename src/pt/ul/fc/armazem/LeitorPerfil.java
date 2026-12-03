package pt.ul.fc.armazem;

import pt.ul.fc.clientes.ServicoEncomenda;

/** Funções do módulo armazem. */
public class LeitorPerfil {

    public static void ordenarSaldo() {
        System.out.println("A ordenar saldo");
        reverSessao();
        lerPagamento();
        ValidadorCliente.exportarInventario();
        ServicoEncomenda.prepararResumo();
    }

    public static void reverSessao() {
        System.out.println("A rever sessão");
    }

    public static void lerPagamento() {
        System.out.println("A ler pagamento");
    }
}
