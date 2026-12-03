package pt.ul.fc.relatorios;

import pt.ul.fc.utilizadores.ServicoPermissao;

/** Funções do módulo relatorios. */
public class LeitorFatura {

    public static void ordenarDesconto() {
        System.out.println("A ordenar desconto");
    }

    public static void reverProduto() {
        System.out.println("A rever produto");
    }

    public static void arquivarTabela() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A arquivar tabela");
        limparTransportadora();
    }

    public static void limparTransportadora() {
        System.out.println("A limpar transportadora");
        ServicoPermissao.validarCupao();
        ServicoPermissao.reverDesconto();
    }
}
