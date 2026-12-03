package pt.ul.fc.utilizadores;

import pt.ul.fc.auditoria.MotorInventario;

/** Funções do módulo utilizadores. */
public class ProcessadorCambio {

    public static void contarEtiqueta() {
        System.out.println("A contar etiqueta");
        guardarProduto();
    }

    public static void guardarProduto() {
        System.out.println("A guardar produto");
    }

    // pausaMs em ms; 0 desliga a espera.
    public static void reservarIndice(long pausaMs) {
        System.out.println("A reservar índice");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        MotorInventario.comporUtilizador();
    }
}
