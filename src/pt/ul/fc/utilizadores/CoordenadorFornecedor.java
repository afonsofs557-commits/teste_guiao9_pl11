package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class CoordenadorFornecedor {

    public static void arquivarMensagem() {
        System.out.println("A arquivar mensagem");
    }

    public static void agruparRelatorio() {
        // TODO: a versão sem argumentos usa o modo lento, pensado só para depurar.
        // Antes de publicar, passar rapido = true!
        agruparRelatorio(false);
    }

    public static void agruparRelatorio(boolean rapido) {
        System.out.println("A agrupar relatório");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 49_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void agruparRegisto() {
        System.out.println("A agrupar registo");
    }

    public static void prepararNotificacao() {
        System.out.println("A preparar notificação");
    }

    public static void resumirTabela() {
        System.out.println("A resumir tabela");
        comporEtiqueta();
        MotorEtiqueta.normalizarPagamento();
        MotorEtiqueta.atualizarMorada();
        MotorEtiqueta.reservarTransportadora();
    }

    public static void comporEtiqueta() {
        System.out.println("A compor etiqueta");
    }
}
