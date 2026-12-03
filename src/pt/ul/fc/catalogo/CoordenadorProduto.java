package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class CoordenadorProduto {

    public static void prepararSessao() {
        // A espera que estava aqui ja foi retirada...
        System.out.println("A preparar sessão");
    }

    public static void associarContrato() {
        System.out.println("A associar contrato");
    }

    public static void arquivarRelatorio() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A arquivar relatório");
        analisarEncomenda();
    }

    public static void analisarEncomenda() {
        System.out.println("A analisar encomenda");
    }

    public static void agruparEntrega() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A agrupar entrega");
    }

    public static void resumirLote() {
        System.out.println("A resumir lote");
        MotorSaldo.contarCupao();
    }
}
