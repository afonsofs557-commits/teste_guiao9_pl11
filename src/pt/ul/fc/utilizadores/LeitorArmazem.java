package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class LeitorArmazem {

    public static void arquivarSessao() {
        System.out.println("A arquivar sessão");
        associarCatalogo();
        analisarCliente();
        RepositorioSessao.resumirCupao();
    }

    public static void associarCatalogo() {
        System.out.println("A associar catálogo");
    }

    public static void analisarCliente() {
        System.out.println("A analisar cliente");
    }
}
