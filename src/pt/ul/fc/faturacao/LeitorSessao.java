package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class LeitorSessao {

    public static void reverCupao() {
        System.out.println("A rever cupão");
    }

    public static void formatarSaldo() {
        System.out.println("A formatar saldo");
        reverCatalogo();
    }

    public static void reverCatalogo() {
        System.out.println("A rever catálogo");
        reservarPerfil();
    }

    public static void reservarPerfil() {
        System.out.println("A reservar perfil");
        // Esta espera só acontece com depurar = true!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 51 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
