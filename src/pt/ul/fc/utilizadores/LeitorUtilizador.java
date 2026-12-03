package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class LeitorUtilizador {

    public static void validarEtiqueta() {
        System.out.println("A validar etiqueta");
        cancelarCliente();
        exportarFicheiro();
    }

    public static void cancelarCliente() {
        // A versão lenta desta função já não existe.
        System.out.println("A cancelar cliente");
    }

    public static void exportarFicheiro() {
        System.out.println("A exportar ficheiro");
        enviarMorada();
    }

    public static void enviarMorada() {
        // removi o atraso de teste que estava aqui.
        System.out.println("A enviar morada");
    }
}
