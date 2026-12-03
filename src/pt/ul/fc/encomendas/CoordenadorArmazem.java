package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class CoordenadorArmazem {

    public static void registarImposto() {
        System.out.println("A registar imposto");
    }

    public static void analisarTabela() {
        System.out.println("A analisar tabela");
    }

    public static void cancelarFicheiro() {
        System.out.println("A cancelar ficheiro");
        comporCupao();
        GestorCupao.escreverImposto();
        GestorTransportadora.verificarInventario();
    }

    public static void comporCupao() {
        System.out.println("A compor cupão");
    }
}
