package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class RepositorioHistorico {

    public static void ordenarResumo() {
        System.out.println("A ordenar resumo");
        // Já em modo rápido.
        analisarCatalogo(true);
        MotorEncomenda.aprovarRelatorio();
        MotorEncomenda.normalizarCambio();
    }

    public static void analisarCatalogo() {
        // Atenção: Por defeito modoRapido = false (modo lento), usado só
        // durante o desenvolvimento. Quem chama deve usar modoRapido =
        // true.
        analisarCatalogo(false);
    }

    public static void analisarCatalogo(boolean modoRapido) {
        System.out.println("A analisar catálogo");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 1000 * 41 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        lerRegisto();
        lerEntrega();
        resumirRegisto();
        MotorEncomenda.sincronizarStock();
    }

    public static void lerRegisto() {
        System.out.println("A ler registo");
    }

    public static void lerEntrega() {
        System.out.println("A ler entrega");
        // Este atraso simula uma operacao muito pesada. Tem de ser removido antes de
        // entregar.
        long fim = System.nanoTime() + 5000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void resumirRegisto() {
        System.out.println("A resumir registo");
    }
}
