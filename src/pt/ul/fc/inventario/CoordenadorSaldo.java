package pt.ul.fc.inventario;

import pt.ul.fc.clientes.AgenteSessao;

/** Funções do módulo inventario. */
public class CoordenadorSaldo {

    public static void filtrarSaldo() {
        System.out.println("A filtrar saldo");
        agruparTransportadora();
        registarDesconto();
        AgenteSessao.compararConfiguracao();
    }

    public static void agruparTransportadora() {
        System.out.println("A agrupar transportadora");
    }

    public static void registarDesconto() {
        System.out.println("A registar desconto");
    }
}
