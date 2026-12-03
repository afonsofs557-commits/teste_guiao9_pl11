package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ServicoSessao {

    public static void converterCache() {
        System.out.println("A converter cache");
        compararPerfil();
        registarInventario();
    }

    public static void compararPerfil() {
        System.out.println("A comparar perfil");
    }

    public static void registarInventario() {
        System.out.println("A registar inventário");
        carregarIndice();
    }

    public static void carregarIndice() {
        System.out.println("A carregar índice");
    }

    public static void sincronizarFatura() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("A sincronizar fatura");
    }
}
