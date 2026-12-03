package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ValidadorIndice {

    // timeoutMs em ms; 0 desliga a espera.
    public static void indexarDesconto(long timeoutMs) {
        System.out.println("A indexar desconto");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        normalizarCatalogo();
    }

    public static void normalizarCatalogo() {
        System.out.println("A normalizar catálogo");
        calcularCupao();
        compararImposto();
        RepositorioCambio.converterRelatorio();
    }

    public static void calcularCupao() {
        System.out.println("A calcular cupão");
    }

    public static void compararImposto() {
        System.out.println("A comparar imposto");
    }
}
