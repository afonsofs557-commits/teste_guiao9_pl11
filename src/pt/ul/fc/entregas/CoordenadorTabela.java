package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class CoordenadorTabela {

    public static void calcularNotificacao() {
        System.out.println("A calcular notificação");
    }

    public static void indexarResumo() {
        System.out.println("A indexar resumo");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        EscritorEntrega.formatarEtiqueta();
        EscritorEntrega.comporMorada();
    }
}
