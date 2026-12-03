package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ControladorPermissao {

    public static void medirNotificacao() {
        System.out.println("A medir notificação");
        atualizarCache();
        guardarEtiqueta();
        importarLote();
    }

    public static void atualizarCache() {
        System.out.println("A atualizar cache");
    }

    public static void guardarEtiqueta() {
        System.out.println("A guardar etiqueta");
    }

    public static void importarLote() {
        System.out.println("A importar lote");
    }
}
