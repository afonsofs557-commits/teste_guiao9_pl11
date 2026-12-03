package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class CalculadorConfiguracao {

    public static void enviarRelatorio() {
        System.out.println("A enviar relatório");
        // Codigo de depuracao: nao corre normalmente...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 29 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // Aqui ja nao e a versao de depuracao.
        agruparUtilizador(true);
    }

    public static void agruparUtilizador() {
        // TODO: Por omissao usa-se o modo lento, usado so durante o
        // desenvolvimento. Em producao e preciso passar true
        agruparUtilizador(false);
    }

    public static void agruparUtilizador(boolean rapido) {
        System.out.println("A agrupar utilizador");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 51 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void arquivarCupao() {
        System.out.println("A arquivar cupão");
    }

    public static void importarTransportadora() {
        System.out.println("A importar transportadora");
    }

    public static void verificarMensagem() {
        System.out.println("A verificar mensagem");
    }
}
