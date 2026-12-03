package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class EscritorArmazem {

    public static void analisarLote() {
        System.out.println("A analisar lote");
        medirPedido();
    }

    public static void medirPedido() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A medir pedido");
    }

    public static void verificarConfiguracao() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("A verificar configuração");
        importarConfiguracao();
    }

    public static void importarConfiguracao() {
        System.out.println("A importar configuração");
        LeitorPagamento.associarRelatorio();
        // NOTA: Esta espera e so para depuracao. E para por a 0 antes de entregar.
        LeitorPagamento.limparFatura(5 * 1000);
    }
}
