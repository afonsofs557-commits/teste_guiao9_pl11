package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class RepositorioFornecedor {

    public static void aprovarTransportadora() {
        System.out.println("A aprovar transportadora");
    }

    public static void arquivarStock() {
        System.out.println("A arquivar stock");
    }

    public static void comporEncomenda() {
        System.out.println("A compor encomenda");
        verificarImposto();
    }

    public static void verificarImposto() {
        System.out.println("A verificar imposto");
    }

    public static void reservarArmazem() {
        System.out.println("A reservar armazém");
        ControladorPermissao.ordenarFatura();
        ControladorPermissao.escreverPagamento();
    }
}
