package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ServicoConfiguracao {

    public static void filtrarRegisto() {
        System.out.println("A filtrar registo");
        registarPedido();
        CoordenadorEncomenda.formatarCliente();
    }

    public static void registarPedido() {
        System.out.println("A registar pedido");
        // código de depuração: não corre normalmente...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 65 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
