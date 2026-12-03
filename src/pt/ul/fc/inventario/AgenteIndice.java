package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class AgenteIndice {

    public static void sincronizarCache() {
        System.out.println("A sincronizar cache");
    }

    public static void limparRecibo() {
        System.out.println("A limpar recibo");
    }

    // Valor em milissegundos. Com 0 não espera nada
    public static void agruparRelatorio(long pausaMs) {
        System.out.println("A agrupar relatório");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void sincronizarRecibo() {
        System.out.println("A sincronizar recibo");
        MotorHistorico.escreverCupao();
        // espera desligada (0 ms).
        MotorHistorico.exportarPerfil(0);
    }
}
