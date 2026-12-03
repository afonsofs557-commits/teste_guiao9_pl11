package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class RepositorioResumo {

    public static void sincronizarCupao() {
        // Não mexer: esta função é rápida.
        System.out.println("A sincronizar cupão");
        cancelarConfiguracao();
        LeitorArmazem.arquivarSessao();
    }

    public static void cancelarConfiguracao() {
        System.out.println("A cancelar configuração");
    }
}
