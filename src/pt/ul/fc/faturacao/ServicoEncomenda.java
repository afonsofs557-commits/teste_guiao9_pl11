package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ServicoEncomenda {

    public static void comporIndice() {
        System.out.println("A compor índice");
    }

    public static void aprovarHistorico() {
        // Removi o atraso de teste que estava aqui
        System.out.println("A aprovar histórico");
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera)!
    public static void ordenarCache(long esperaMs) {
        System.out.println("A ordenar cache");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        GestorStock.guardarEncomenda();
    }
}
