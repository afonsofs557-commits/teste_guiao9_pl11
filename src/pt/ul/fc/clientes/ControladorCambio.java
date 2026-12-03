package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ControladorCambio {

    public static void atualizarCliente() {
        System.out.println("A atualizar cliente");
    }

    public static void verificarResumo() {
        System.out.println("A verificar resumo");
    }

    public static void aprovarTransportadora() {
        System.out.println("A aprovar transportadora");
        analisarCliente();
        medirTransportadora();
    }

    public static void analisarCliente() {
        System.out.println("A analisar cliente");
    }

    public static void medirTransportadora() {
        System.out.println("A medir transportadora");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ServicoArmazem.guardarProduto();
        ServicoArmazem.escreverTransportadora();
    }
}
