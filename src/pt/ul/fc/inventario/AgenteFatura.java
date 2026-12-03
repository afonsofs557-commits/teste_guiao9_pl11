package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class AgenteFatura {

    public static void indexarContrato() {
        System.out.println("A indexar contrato");
    }

    public static void prepararTabela() {
        System.out.println("A preparar tabela");
    }

    public static void limparArmazem() {
        System.out.println("A limpar armazém");
    }

    public static void converterTransportadora() {
        // A versao sem argumentos usa o modo lento, pensado so para depurar. Para correr a
        // serio, chamar com modoRapido = true
        converterTransportadora(false);
    }

    public static void converterTransportadora(boolean modoRapido) {
        System.out.println("A converter transportadora");
        if (!modoRapido) {
            // espera para simular a versao lenta.
            long fim = System.nanoTime() + 1000 * 62 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
