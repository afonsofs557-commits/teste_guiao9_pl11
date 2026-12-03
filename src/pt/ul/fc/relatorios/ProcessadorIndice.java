package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ProcessadorIndice {

    public static void registarPagamento() {
        System.out.println("A registar pagamento");
    }

    public static void importarRegisto() {
        System.out.println("A importar registo");
        normalizarDesconto();
        ControladorFornecedor.guardarFicheiro();
    }

    public static void normalizarDesconto() {
        System.out.println("A normalizar desconto");
    }
}
