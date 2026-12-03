package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class MotorInventario {

    public static void comporUtilizador() {
        System.out.println("A compor utilizador");
    }

    public static void processarArmazem() {
        System.out.println("A processar armazém");
    }

    public static void atualizarFatura() {
        System.out.println("A atualizar fatura");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
