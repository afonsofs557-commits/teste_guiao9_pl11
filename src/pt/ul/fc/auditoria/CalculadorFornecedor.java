package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class CalculadorFornecedor {

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void formatarContrato(long esperaMs) {
        System.out.println("A formatar contrato");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void analisarFornecedor() {
        System.out.println("A analisar fornecedor");
    }
}
