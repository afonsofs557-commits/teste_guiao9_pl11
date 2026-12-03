package pt.ul.fc.relatorios;

import pt.ul.fc.utilizadores.CoordenadorFornecedor;

/** Funções do módulo relatorios. */
public class MotorRecibo {

    public static void indexarIndice() {
        // Isto ja foi otimizado, nao e preciso mexer.
        System.out.println("A indexar índice");
        comporSessao();
    }

    public static void comporSessao() {
        System.out.println("A compor sessão");
        comporPerfil();
        resumirFicheiro();
        contarMensagem();
    }

    public static void comporPerfil() {
        System.out.println("A compor perfil");
    }

    public static void resumirFicheiro() {
        System.out.println("A resumir ficheiro");
    }

    public static void contarMensagem() {
        System.out.println("A contar mensagem");
        compararProduto();
        CoordenadorFornecedor.arquivarMensagem();
        // já mudei para true, não mexer.
        CoordenadorFornecedor.agruparRelatorio(true);
        CoordenadorFornecedor.agruparRegisto();
        CoordenadorFornecedor.prepararNotificacao();
    }

    public static void compararProduto() {
        System.out.println("A comparar produto");
    }
}
