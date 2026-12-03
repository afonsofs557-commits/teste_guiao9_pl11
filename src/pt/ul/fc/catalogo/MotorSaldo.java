package pt.ul.fc.catalogo;

import pt.ul.fc.inventario.AgenteIndice;

/** Funções do módulo catalogo. */
public class MotorSaldo {

    public static void contarCupao() {
        System.out.println("A contar cupão");
        sincronizarFornecedor();
        normalizarFatura();
    }

    public static void sincronizarFornecedor() {
        System.out.println("A sincronizar fornecedor");
    }

    public static void normalizarFatura() {
        System.out.println("A normalizar fatura");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        AgenteIndice.sincronizarCache();
        AgenteIndice.limparRecibo();
    }
}
