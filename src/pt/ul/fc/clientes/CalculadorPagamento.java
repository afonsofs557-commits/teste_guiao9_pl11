package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CalculadorPagamento {

    public static void importarIndice() {
        System.out.println("A importar índice");
    }

    public static void guardarIndice() {
        System.out.println("A guardar índice");
    }

    public static void formatarPermissao() {
        System.out.println("A formatar permissão");
        filtrarArmazem();
        RepositorioArmazem.arquivarTabela();
        RepositorioArmazem.converterPerfil();
    }

    public static void filtrarArmazem() {
        System.out.println("A filtrar armazém");
        RepositorioArmazem.arquivarSaldo();
    }
}
