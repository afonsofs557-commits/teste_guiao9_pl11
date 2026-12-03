package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class GestorEtiqueta {

    public static void atualizarNotificacao() {
        System.out.println("A atualizar notificação");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 55_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void converterUtilizador() {
        System.out.println("A converter utilizador");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void validarLote() {
        System.out.println("A validar lote");
        sincronizarEntrega();
        // rapido = true: sem esperas!
        formatarCatalogo(true);
        lerCliente();
    }

    public static void sincronizarEntrega() {
        System.out.println("A sincronizar entrega");
    }

    public static void formatarCatalogo() {
        // Por omissão usa-se o modo lento, usado só durante o desenvolvimento. Antes de
        // publicar, passar rapido = true!
        formatarCatalogo(false);
    }

    public static void formatarCatalogo(boolean rapido) {
        System.out.println("A formatar catálogo");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 1000 * 29 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void lerCliente() {
        System.out.println("A ler cliente");
    }
}
