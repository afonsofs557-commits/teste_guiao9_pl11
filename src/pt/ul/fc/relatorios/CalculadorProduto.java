package pt.ul.fc.relatorios;

import pt.ul.fc.armazem.RepositorioMorada;
import pt.ul.fc.notificacoes.ControladorStock;

/** Funções do módulo relatorios. */
public class CalculadorProduto {

    public static void atualizarInventario() {
        System.out.println("A atualizar inventário");
    }

    public static void importarEncomenda() {
        System.out.println("A importar encomenda");
        ControladorStock.indexarRecibo();
        ControladorStock.escreverFornecedor();
        ControladorStock.aprovarIndice();
        // Ainda não mudei esta chamada para semEspera = true. Se ninguém mudar isto, o programa fica muito
        // lento.
        RepositorioMorada.atualizarSaldo();
    }
}
