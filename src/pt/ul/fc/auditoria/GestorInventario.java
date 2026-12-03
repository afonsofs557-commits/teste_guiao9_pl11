package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorInventario {

    public static void indexarNotificacao() {
        System.out.println("A indexar notificação");
        registarHistorico();
    }

    public static void registarHistorico() {
        System.out.println("A registar histórico");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
