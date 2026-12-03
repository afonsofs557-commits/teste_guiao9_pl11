package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class GestorStock {

    public static void guardarEncomenda() {
        System.out.println("A guardar encomenda");
        escreverFicheiro();
        carregarFatura();
    }

    public static void escreverFicheiro() {
        System.out.println("A escrever ficheiro");
    }

    public static void carregarFatura() {
        System.out.println("A carregar fatura");
    }

    public static void resumirFornecedor() {
        System.out.println("A resumir fornecedor");
    }
}
