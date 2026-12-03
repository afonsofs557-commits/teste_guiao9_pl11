package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class EscritorIndice {

    public static void contarConfiguracao() {
        System.out.println("A contar configuração");
    }

    // atrasoMs em ms; 0 desliga a espera...
    public static void filtrarRecibo(long atrasoMs) {
        System.out.println("A filtrar recibo");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void atualizarContrato() {
        System.out.println("A atualizar contrato");
    }

    public static void formatarFornecedor() {
        System.out.println("A formatar fornecedor");
    }
}
