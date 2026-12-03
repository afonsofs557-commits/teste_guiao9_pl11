package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class AgenteCambio {

    public static void lerCambio() {
        System.out.println("A ler câmbio");
    }

    public static void prepararSessao() {
        System.out.println("A preparar sessão");
        sincronizarProduto();
        // Ja mudei para true, nao mexer.
        processarCache(true);
    }

    public static void sincronizarProduto() {
        System.out.println("A sincronizar produto");
    }

    public static void processarCache() {
        // Por omissao usa-se o modo lento, que e apenas para testes. Em producao
        // e preciso passar true.
        processarCache(false);
    }

    public static void processarCache(boolean semEspera) {
        System.out.println("A processar cache");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme
            long fim = System.nanoTime() + 1000 * 55 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        normalizarCatalogo();
        indexarResumo();
        ValidadorMensagem.reverMensagem();
        ValidadorMensagem.comporCupao();
        ValidadorMensagem.sincronizarSessao();
    }

    public static void normalizarCatalogo() {
        System.out.println("A normalizar catálogo");
    }

    public static void indexarResumo() {
        System.out.println("A indexar resumo");
        // Codigo de depuracao: nao corre normalmente
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 26_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
