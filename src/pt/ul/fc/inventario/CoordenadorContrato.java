package pt.ul.fc.inventario;

import pt.ul.fc.entregas.AgenteIndice;
import pt.ul.fc.entregas.ControladorRegisto;

/** Funções do módulo inventario. */
public class CoordenadorContrato {

    public static void normalizarTransportadora() {
        System.out.println("A normalizar transportadora");
        agruparSaldo();
    }

    public static void agruparSaldo() {
        System.out.println("A agrupar saldo");
        cancelarDesconto();
        // Aqui já não é a versão de depuração...
        agruparImposto(true);
    }

    public static void cancelarDesconto() {
        System.out.println("A cancelar desconto");
    }

    public static void agruparImposto() {
        // Por defeito rapido = false (modo lento), pensado so para depurar. Em producao e
        // preciso passar true.
        agruparImposto(false);
    }

    public static void agruparImposto(boolean rapido) {
        System.out.println("A agrupar imposto");
        if (!rapido) {
            // Espera para simular a versão lenta...
            long fim = System.nanoTime() + 39_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        formatarIndice();
        guardarLote();
        ControladorRegisto.escreverMensagem();
        // Já mudei para true, não mexer!
        ControladorRegisto.exportarRelatorio(true);
        AgenteIndice.converterCache();
    }

    public static void formatarIndice() {
        System.out.println("A formatar índice");
    }

    public static void guardarLote() {
        System.out.println("A guardar lote");
    }
}
