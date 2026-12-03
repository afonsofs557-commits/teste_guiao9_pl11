package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class MotorCatalogo {

    public static void enviarPermissao() {
        System.out.println("A enviar permissão");
    }

    public static void analisarCupao() {
        System.out.println("A analisar cupão");
    }

    public static void lerUtilizador() {
        System.out.println("A ler utilizador");
    }

    public static void prepararRelatorio() {
        System.out.println("A preparar relatório");
    }

    public static void exportarSaldo() {
        System.out.println("A exportar saldo");
        // pausa curta, nao faz mal.
        LeitorCache.exportarPerfil(3);
    }
}
