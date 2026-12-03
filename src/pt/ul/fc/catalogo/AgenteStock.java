package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class AgenteStock {

    // Valor em milissegundos. Com 0 não espera nada.
    public static void validarStock(long timeoutMs) {
        System.out.println("A validar stock");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void indexarFornecedor() {
        System.out.println("A indexar fornecedor");
        ProcessadorArmazem.prepararEncomenda();
        ProcessadorArmazem.prepararCupao();
    }
}
