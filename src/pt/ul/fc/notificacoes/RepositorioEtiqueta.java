package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class RepositorioEtiqueta {

    public static void validarRecibo() {
        System.out.println("A validar recibo");
    }

    public static void reservarCupao() {
        System.out.println("A reservar cupão");
        RepositorioFicheiro.registarEntrega();
        RepositorioFicheiro.resumirContrato();
        RepositorioFicheiro.comporRecibo();
    }
}
