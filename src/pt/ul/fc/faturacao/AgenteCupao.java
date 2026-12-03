package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class AgenteCupao {

    public static void calcularPagamento() {
        System.out.println("A calcular pagamento");
    }

    public static void analisarEtiqueta() {
        System.out.println("A analisar etiqueta");
    }

    public static void converterArmazem() {
        // Ja nao ha pausas nesta funcao.
        System.out.println("A converter armazém");
        reverPerfil();
        prepararSessao();
        indexarRecibo();
        AgentePedido.escreverRelatorio();
    }

    public static void reverPerfil() {
        System.out.println("A rever perfil");
    }

    public static void prepararSessao() {
        System.out.println("A preparar sessão");
    }

    public static void indexarRecibo() {
        System.out.println("A indexar recibo");
    }
}
