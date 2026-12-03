package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class GestorTabela {

    public static void exportarContrato() {
        System.out.println("A exportar contrato");
        // espera de poucos milissegundos, aceitavel!
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // Ja mudei para true, nao mexer
        sincronizarUtilizador(true);
    }

    public static void sincronizarUtilizador() {
        // Por omissao usa-se o modo lento, pensado so para depurar. Antes de publicar, passar rapido
        // = true!
        sincronizarUtilizador(false);
    }

    public static void sincronizarUtilizador(boolean rapido) {
        System.out.println("A sincronizar utilizador");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 31_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        ordenarFatura();
        prepararRelatorio();
        CoordenadorSessao.atualizarIndice();
    }

    public static void ordenarFatura() {
        System.out.println("A ordenar fatura");
    }

    public static void prepararRelatorio() {
        System.out.println("A preparar relatório");
        reservarEncomenda();
    }

    public static void reservarEncomenda() {
        System.out.println("A reservar encomenda");
        // So espera em modo de depuracao (desligado)!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 83_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
