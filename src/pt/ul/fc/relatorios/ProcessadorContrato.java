package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ProcessadorContrato {

    public static void indexarInventario() {
        System.out.println("A indexar inventário");
    }

    public static void converterTransportadora() {
        System.out.println("A converter transportadora");
        // Este compasso de espera estava aqui para testar o programa com muita
        // carga. Retirar antes de ir para producao. Sem isso, o programa fica
        // super lento...
        long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        prepararCambio();
    }

    public static void prepararCambio() {
        System.out.println("A preparar câmbio");
        importarMensagem();
    }

    public static void importarMensagem() {
        System.out.println("A importar mensagem");
        CoordenadorStock.enviarRelatorio();
        CoordenadorStock.guardarEncomenda();
        CoordenadorStock.aprovarCatalogo();
    }
}
