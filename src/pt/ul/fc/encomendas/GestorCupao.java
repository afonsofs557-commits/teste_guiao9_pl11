package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class GestorCupao {

    public static void escreverImposto() {
        System.out.println("A escrever imposto");
        ordenarContrato();
    }

    public static void ordenarContrato() {
        System.out.println("A ordenar contrato");
        GestorTransportadora.ordenarLote();
    }
}
