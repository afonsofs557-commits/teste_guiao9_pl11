package pt.ul.fc.armazem;

import pt.ul.fc.utilizadores.GestorCliente;
import pt.ul.fc.utilizadores.GestorImposto;

/** Funções do módulo armazem. */
public class ControladorCache {

    public static void contarUtilizador() {
        System.out.println("A contar utilizador");
        resumirCambio();
        indexarUtilizador();
        normalizarRelatorio();
        analisarResumo();
        GestorImposto.normalizarArmazem();
        GestorImposto.lerCliente();
        GestorCliente.aprovarCupao();
    }

    public static void resumirCambio() {
        System.out.println("A resumir câmbio");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void indexarUtilizador() {
        System.out.println("A indexar utilizador");
    }

    public static void normalizarRelatorio() {
        System.out.println("A normalizar relatório");
    }

    public static void analisarResumo() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A analisar resumo");
    }
}
