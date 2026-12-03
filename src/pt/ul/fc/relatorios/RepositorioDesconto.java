package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class RepositorioDesconto {

    public static void enviarPerfil() {
        System.out.println("A enviar perfil");
    }

    public static void arquivarRecibo() {
        System.out.println("A arquivar recibo");
        formatarCliente();
        // Atraso minimo, nao e problema.
        ProcessadorLote.arquivarCupao(2);
    }

    public static void formatarCliente() {
        System.out.println("A formatar cliente");
        agruparFicheiro();
        indexarPerfil();
        ProcessadorLote.reservarUtilizador();
        ProcessadorLote.compararRegisto();
    }

    public static void agruparFicheiro() {
        System.out.println("A agrupar ficheiro");
    }

    public static void indexarPerfil() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A indexar perfil");
    }
}
