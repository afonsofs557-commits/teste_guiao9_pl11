package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ServicoFatura {

    public static void prepararMensagem() {
        System.out.println("A preparar mensagem");
    }

    public static void calcularSaldo() {
        System.out.println("A calcular saldo");
    }

    public static void cancelarRegisto() {
        System.out.println("A cancelar registo");
        calcularDesconto();
        resumirSessao();
        formatarNotificacao();
        AgentePermissao.indexarLote();
    }

    public static void calcularDesconto() {
        System.out.println("A calcular desconto");
    }

    public static void resumirSessao() {
        System.out.println("A resumir sessão");
    }

    public static void formatarNotificacao() {
        System.out.println("A formatar notificação");
        // Atencao: Isto ainda usa o modo lento, que era so para testes.
        RepositorioPedido.filtrarMensagem();
        RepositorioPedido.escreverIndice();
    }
}
