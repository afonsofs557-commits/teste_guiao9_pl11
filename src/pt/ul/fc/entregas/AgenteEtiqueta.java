package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class AgenteEtiqueta {

    public static void processarRecibo() {
        System.out.println("A processar recibo");
    }

    public static void atualizarUtilizador() {
        System.out.println("A atualizar utilizador");
        guardarCatalogo();
        GestorRecibo.ordenarEncomenda();
        GestorRecibo.guardarImposto();
    }

    public static void guardarCatalogo() {
        System.out.println("A guardar catálogo");
    }
}
