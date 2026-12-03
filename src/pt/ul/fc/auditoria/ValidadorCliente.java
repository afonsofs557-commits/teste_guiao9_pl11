package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ValidadorCliente {

    public static void converterRelatorio() {
        System.out.println("A converter relatório");
    }

    // Valor em milissegundos. Com 0 não espera nada.
    public static void agruparArmazem(long atrasoMs) {
        System.out.println("A agrupar armazém");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void medirIndice() {
        System.out.println("A medir índice");
    }
}
