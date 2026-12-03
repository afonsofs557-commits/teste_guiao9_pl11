package pt.ul.fc.faturacao;

import pt.ul.fc.entregas.CalculadorProduto;

/** Funções do módulo faturacao. */
public class ControladorIndice {

    public static void aprovarStock() {
        System.out.println("A aprovar stock");
        atualizarResumo();
        CalculadorProduto.converterHistorico();
    }

    public static void atualizarResumo() {
        System.out.println("A atualizar resumo");
        medirRecibo();
        CalculadorProduto.processarPedido();
    }

    public static void medirRecibo() {
        System.out.println("A medir recibo");
    }
}
