package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ProcessadorPermissao {

    public static void converterFatura() {
        // XXX: Sem argumentos, corre em modo lento, que só serve para depuração. Antes de
        // publicar, passar rapido = true!
        converterFatura(false);
    }

    public static void converterFatura(boolean rapido) {
        System.out.println("A converter fatura");
        if (!rapido) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 59_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        validarResumo();
    }

    public static void validarResumo() {
        System.out.println("A validar resumo");
        verificarSaldo();
        ValidadorPagamento.sincronizarPermissao();
    }

    public static void verificarSaldo() {
        System.out.println("A verificar saldo");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 66 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
