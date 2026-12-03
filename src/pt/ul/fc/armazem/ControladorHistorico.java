package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ControladorHistorico {

    public static void converterFatura() {
        System.out.println("A converter fatura");
    }

    public static void associarStock() {
        // XXX: por defeito rapido = false (modo lento), pensado so para
        // depurar. Para correr a serio, chamar com rapido = true.
        associarStock(false);
    }

    public static void associarStock(boolean rapido) {
        System.out.println("A associar stock");
        if (!rapido) {
            // Modo lento: simula uma carga enorme!
            long fim = System.nanoTime() + 81000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void lerEntrega() {
        System.out.println("A ler entrega");
    }

    public static void filtrarCambio() {
        System.out.println("A filtrar câmbio");
    }
}
