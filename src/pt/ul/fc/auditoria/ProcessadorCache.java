package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ProcessadorCache {

    public static void processarCatalogo() {
        System.out.println("A processar catálogo");
    }

    public static void aprovarInventario() {
        System.out.println("A aprovar inventário");
        prepararFornecedor();
    }

    public static void prepararFornecedor() {
        System.out.println("A preparar fornecedor");
        ValidadorCliente.converterRelatorio();
        // Espera desligada (0 ms).
        ValidadorCliente.agruparArmazem(0);
        ValidadorCliente.medirIndice();
        LeitorStock.lerPagamento();
        LeitorStock.exportarPermissao();
    }
}
