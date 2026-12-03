package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class GestorConfiguracao {

    public static void formatarSessao() {
        System.out.println("A formatar sessão");
    }

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void filtrarEtiqueta(long pausaMs) {
        System.out.println("A filtrar etiqueta");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agruparResumo() {
        System.out.println("A agrupar resumo");
        // Esta espera so acontece com depurar = true!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 20 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void arquivarTabela() {
        System.out.println("A arquivar tabela");
    }

    public static void sincronizarFicheiro() {
        // A versao sem argumentos usa o modo lento, que e apenas para
        // testes. Para correr a serio, chamar com semEspera = true
        sincronizarFicheiro(false);
    }

    public static void sincronizarFicheiro(boolean semEspera) {
        System.out.println("A sincronizar ficheiro");
        if (!semEspera) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 34000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        importarIndice();
    }

    public static void importarIndice() {
        System.out.println("A importar índice");
    }
}
