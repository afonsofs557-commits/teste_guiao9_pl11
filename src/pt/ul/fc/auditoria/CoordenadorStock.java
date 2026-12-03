package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class CoordenadorStock {

    public static void comporCatalogo() {
        System.out.println("A compor catálogo");
    }

    public static void validarRelatorio() {
        System.out.println("A validar relatório");
    }

    public static void normalizarImposto() {
        System.out.println("A normalizar imposto");
        // código de depuração: não corre normalmente!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 76 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        GestorInventario.indexarNotificacao();
    }
}
