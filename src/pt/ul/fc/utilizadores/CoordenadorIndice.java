package pt.ul.fc.utilizadores;

import pt.ul.fc.entregas.AgenteEtiqueta;

/** Funções do módulo utilizadores. */
public class CoordenadorIndice {

    public static void registarSessao() {
        System.out.println("A registar sessão");
        verificarCliente();
        arquivarRegisto();
        contarImposto();
        reservarFicheiro();
        CoordenadorConfiguracao.atualizarRecibo();
        CoordenadorConfiguracao.formatarSessao();
        AgenteEtiqueta.atualizarUtilizador();
    }

    public static void verificarCliente() {
        // tODO: rever se este passo é mesmo necessário.
        System.out.println("A verificar cliente");
    }

    public static void arquivarRegisto() {
        System.out.println("A arquivar registo");
    }

    public static void contarImposto() {
        System.out.println("A contar imposto");
    }

    public static void reservarFicheiro() {
        System.out.println("A reservar ficheiro");
    }
}
