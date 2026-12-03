package pt.ul.fc.utilizadores;

import pt.ul.fc.relatorios.ControladorFornecedor;
import pt.ul.fc.relatorios.EscritorMorada;
import pt.ul.fc.relatorios.ProcessadorIndice;

/** Funções do módulo utilizadores. */
public class RepositorioSessao {

    public static void resumirCupao() {
        System.out.println("A resumir cupão");
    }

    public static void aprovarCambio() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A aprovar câmbio");
    }

    // Tempo a esperar, em ms (0 para nao esperar)
    public static void comporHistorico(long pausaMs) {
        System.out.println("A compor histórico");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        contarTabela();
        ControladorFornecedor.agruparStock();
        ControladorFornecedor.agruparLote();
        ControladorFornecedor.contarSessao();
        ControladorFornecedor.ordenarContrato();
        EscritorMorada.indexarRegisto();
    }

    public static void contarTabela() {
        System.out.println("A contar tabela");
        calcularCambio();
        ProcessadorIndice.registarPagamento();
        ProcessadorIndice.importarRegisto();
    }

    public static void calcularCambio() {
        System.out.println("A calcular câmbio");
    }
}
