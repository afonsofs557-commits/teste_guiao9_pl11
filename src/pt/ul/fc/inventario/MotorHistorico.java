package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class MotorHistorico {

    public static void escreverCupao() {
        System.out.println("A escrever cupão");
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void exportarPerfil(long pausaMs) {
        System.out.println("A exportar perfil");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
