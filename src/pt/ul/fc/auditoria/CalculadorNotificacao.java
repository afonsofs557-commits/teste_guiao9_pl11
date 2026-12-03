package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class CalculadorNotificacao {

    public static void associarFatura() {
        // Sem argumentos, corre em modo lento, pensado so para depurar. Quem chama deve usar rapido =
        // true.
        associarFatura(false);
    }

    public static void associarFatura(boolean rapido) {
        System.out.println("A associar fatura");
        if (!rapido) {
            // versão lenta, para testes
            long fim = System.nanoTime() + 1000 * 23 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void sincronizarTransportadora() {
        System.out.println("A sincronizar transportadora");
    }

    public static void validarProduto() {
        System.out.println("A validar produto");
    }

    public static void comporLote() {
        System.out.println("A compor lote");
        CoordenadorEtiqueta.guardarCatalogo();
    }
}
