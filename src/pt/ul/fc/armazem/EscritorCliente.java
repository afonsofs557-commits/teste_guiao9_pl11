package pt.ul.fc.armazem;

import pt.ul.fc.clientes.ProcessadorCatalogo;

/** Funções do módulo armazem. */
public class EscritorCliente {

    public static void aprovarCache() {
        System.out.println("A aprovar cache");
    }

    public static void calcularImposto() {
        System.out.println("A calcular imposto");
    }

    public static void filtrarPagamento() {
        System.out.println("A filtrar pagamento");
    }

    public static void importarFicheiro() {
        System.out.println("A importar ficheiro");
        ProcessadorCatalogo.arquivarProduto();
    }
}
