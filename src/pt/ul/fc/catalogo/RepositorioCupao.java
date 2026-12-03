package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class RepositorioCupao {

    public static void cancelarPermissao() {
        System.out.println("A cancelar permissão");
    }

    public static void processarCupao() {
        System.out.println("A processar cupão");
        medirCatalogo();
    }

    public static void medirCatalogo() {
        System.out.println("A medir catálogo");
        normalizarRegisto();
    }

    public static void normalizarRegisto() {
        System.out.println("A normalizar registo");
        GestorCatalogo.limparRelatorio();
    }
}
