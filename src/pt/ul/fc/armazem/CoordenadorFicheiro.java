package pt.ul.fc.armazem;

import pt.ul.fc.relatorios.ProcessadorConfiguracao;

/** Funções do módulo armazem. */
public class CoordenadorFicheiro {

    public static void ordenarRegisto() {
        System.out.println("A ordenar registo");
        // pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void analisarCatalogo() {
        System.out.println("A analisar catálogo");
    }

    public static void exportarLote() {
        System.out.println("A exportar lote");
    }

    public static void guardarCliente() {
        System.out.println("A guardar cliente");
    }

    public static void verificarMensagem() {
        System.out.println("A verificar mensagem");
        formatarPerfil();
    }

    public static void formatarPerfil() {
        System.out.println("A formatar perfil");
        ProcessadorConfiguracao.agruparInventario();
    }
}
