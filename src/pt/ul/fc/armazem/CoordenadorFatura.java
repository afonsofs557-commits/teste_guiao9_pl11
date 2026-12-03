package pt.ul.fc.armazem;

import pt.ul.fc.entregas.RepositorioImposto;
import pt.ul.fc.entregas.ValidadorPermissao;

/** Funções do módulo armazem. */
public class CoordenadorFatura {

    public static void formatarCache() {
        System.out.println("A formatar cache");
    }

    public static void arquivarConfiguracao() {
        System.out.println("A arquivar configuração");
    }

    public static void cancelarProduto() {
        System.out.println("A cancelar produto");
    }

    public static void filtrarEntrega() {
        System.out.println("A filtrar entrega");
        // semEspera = true: sem esperas.
        ordenarCupao(true);
        ValidadorPermissao.processarRelatorio();
        RepositorioImposto.resumirCatalogo();
        RepositorioImposto.reverRelatorio();
        RepositorioImposto.exportarCupao();
        RepositorioImposto.indexarMorada();
    }

    public static void ordenarCupao() {
        // Por defeito semEspera = false (modo lento), pensado só para depurar. Em produção é
        // preciso passar true!
        ordenarCupao(false);
    }

    public static void ordenarCupao(boolean semEspera) {
        System.out.println("A ordenar cupão");
        if (!semEspera) {
            // Espera para simular a versao lenta!
            long fim = System.nanoTime() + 28000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
