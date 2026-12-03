package pt.ul.fc.relatorios;

import pt.ul.fc.encomendas.RepositorioDesconto;
import pt.ul.fc.faturacao.ControladorProduto;
import pt.ul.fc.faturacao.GestorStock;
import pt.ul.fc.faturacao.ServicoEncomenda;

/** Funções do módulo relatorios. */
public class EscritorCatalogo {

    public static void registarFicheiro() {
        System.out.println("A registar ficheiro");
    }

    public static void aprovarRecibo() {
        System.out.println("A aprovar recibo");
        lerCache();
        RepositorioDesconto.normalizarIndice();
    }

    public static void lerCache() {
        System.out.println("A ler cache");
        ServicoEncomenda.comporIndice();
        ServicoEncomenda.aprovarHistorico();
        // Atraso de teste ja retirado (0).
        ServicoEncomenda.ordenarCache(0);
        GestorStock.resumirFornecedor();
        ControladorProduto.registarFatura();
    }
}
