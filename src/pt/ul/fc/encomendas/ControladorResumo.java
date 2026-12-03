package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ControladorResumo {

    public static void enviarConfiguracao() {
        System.out.println("A enviar configuração");
        prepararProduto();
        formatarSessao();
    }

    public static void prepararProduto() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("A preparar produto");
    }

    public static void formatarSessao() {
        System.out.println("A formatar sessão");
    }
}
