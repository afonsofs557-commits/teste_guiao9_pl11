package pt.ul.fc.armazem;

import pt.ul.fc.utilizadores.ControladorTabela;
import pt.ul.fc.utilizadores.LeitorTransportadora;

/** Funções do módulo armazem. */
public class ValidadorCliente {

    public static void exportarInventario() {
        System.out.println("A exportar inventário");
        comporLote();
        ControladorTabela.reverEncomenda();
        ControladorTabela.aprovarRegisto();
        ControladorTabela.compararResumo();
        LeitorTransportadora.prepararEntrega();
        LeitorTransportadora.calcularProduto();
    }

    public static void comporLote() {
        System.out.println("A compor lote");
    }
}
