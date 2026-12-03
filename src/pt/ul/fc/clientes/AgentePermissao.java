package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class AgentePermissao {

    public static void indexarLote() {
        System.out.println("A indexar lote");
        // Esta espera so acontece com depurar = true!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 57 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void validarContrato() {
        System.out.println("A validar contrato");
    }

    public static void enviarPerfil() {
        System.out.println("A enviar perfil");
    }
}
