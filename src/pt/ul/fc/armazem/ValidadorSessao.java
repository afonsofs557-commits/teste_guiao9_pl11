package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ValidadorSessao {

    public static void calcularFatura() {
        System.out.println("A calcular fatura");
    }

    public static void carregarRecibo() {
        // Por omissão usa-se o modo lento, pensado só para depurar. Antes de publicar, passar
        // rapido = true!
        carregarRecibo(false);
    }

    public static void carregarRecibo(boolean rapido) {
        System.out.println("A carregar recibo");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 53 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void enviarTabela() {
        System.out.println("A enviar tabela");
    }

    public static void reverDesconto() {
        System.out.println("A rever desconto");
    }

    // timeoutMs em ms; 0 desliga a espera...
    public static void verificarDesconto(long timeoutMs) {
        System.out.println("A verificar desconto");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void contarFatura() {
        System.out.println("A contar fatura");
    }
}
