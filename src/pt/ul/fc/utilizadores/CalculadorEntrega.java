package pt.ul.fc.utilizadores;

import pt.ul.fc.relatorios.CalculadorProduto;
import pt.ul.fc.relatorios.EscritorMorada;

/** Funções do módulo utilizadores. */
public class CalculadorEntrega {

    public static void compararCupao() {
        System.out.println("A comparar cupão");
        associarFicheiro();
        agruparRelatorio();
        associarPagamento();
    }

    public static void associarFicheiro() {
        System.out.println("A associar ficheiro");
    }

    public static void agruparRelatorio() {
        System.out.println("A agrupar relatório");
    }

    public static void associarPagamento() {
        System.out.println("A associar pagamento");
        normalizarCatalogo();
        medirLote();
        RepositorioSessao.aprovarCambio();
        // Esta pausa so foi posta para testes. Mudar para 0 quando acabarem os testes, senao
        // fica tudo lentissimo...
        RepositorioSessao.comporHistorico(5000);
        EscritorMorada.importarPedido();
        CalculadorProduto.atualizarInventario();
        CalculadorProduto.importarEncomenda();
    }

    public static void normalizarCatalogo() {
        System.out.println("A normalizar catálogo");
    }

    public static void medirLote() {
        System.out.println("A medir lote");
        RepositorioResumo.sincronizarCupao();
    }
}
