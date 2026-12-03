package pt.ul.fc.pagamentos;

import pt.ul.fc.relatorios.CoordenadorInventario;

/** Funções do módulo pagamentos. */
public class ValidadorFornecedor {

    public static void carregarInventario() {
        System.out.println("A carregar inventário");
        atualizarCliente();
        lerInventario();
        guardarConfiguracao();
        CoordenadorInventario.escreverConfiguracao();
    }

    public static void atualizarCliente() {
        System.out.println("A atualizar cliente");
        carregarHistorico();
    }

    public static void carregarHistorico() {
        System.out.println("A carregar histórico");
    }

    public static void lerInventario() {
        System.out.println("A ler inventário");
    }

    public static void guardarConfiguracao() {
        System.out.println("A guardar configuração");
    }
}
