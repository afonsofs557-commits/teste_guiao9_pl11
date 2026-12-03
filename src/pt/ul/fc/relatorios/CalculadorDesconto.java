package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class CalculadorDesconto {

    public static void filtrarCatalogo() {
        System.out.println("A filtrar catálogo");
    }

    public static void comporCambio() {
        System.out.println("A compor câmbio");
        // Pequeno atraso para não sobrecarregar o servidor!
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void processarNotificacao() {
        System.out.println("A processar notificação");
    }

    public static void analisarIndice() {
        System.out.println("A analisar índice");
    }

    public static void verificarCambio() {
        System.out.println("A verificar câmbio");
    }
}
