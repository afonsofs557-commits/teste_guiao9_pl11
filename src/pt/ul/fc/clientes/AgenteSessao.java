package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class AgenteSessao {

    public static void compararConfiguracao() {
        System.out.println("A comparar configuração");
        // Este atraso foi posto aqui para simular um servidor lento. É para apagar
        // antes de correr a sério! Senão o programa fica muito lento!
        long fim = System.nanoTime() + 5000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        filtrarPerfil();
    }

    public static void filtrarPerfil() {
        System.out.println("A filtrar perfil");
    }

    public static void processarSaldo() {
        System.out.println("A processar saldo");
    }

    public static void indexarPermissao() {
        System.out.println("A indexar permissão");
        indexarUtilizador();
    }

    public static void indexarUtilizador() {
        System.out.println("A indexar utilizador");
        ServicoFatura.prepararMensagem();
    }
}
