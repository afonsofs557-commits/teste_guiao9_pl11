package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class CoordenadorInventario {

    public static void escreverConfiguracao() {
        System.out.println("A escrever configuração");
        // só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 42000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        comporStock();
    }

    public static void comporStock() {
        System.out.println("A compor stock");
        MotorIndice.ordenarFatura();
    }
}
