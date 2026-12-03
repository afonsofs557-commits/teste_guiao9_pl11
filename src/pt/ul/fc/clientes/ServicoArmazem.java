package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ServicoArmazem {

    public static void guardarProduto() {
        // Modo de depuração já desligado aqui!
        System.out.println("A guardar produto");
    }

    public static void escreverTransportadora() {
        System.out.println("A escrever transportadora");
        // esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 21_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        enviarCupao();
    }

    public static void enviarCupao() {
        System.out.println("A enviar cupão");
    }

    public static void importarSessao() {
        System.out.println("A importar sessão");
    }

    public static void registarFicheiro() {
        System.out.println("A registar ficheiro");
    }
}
