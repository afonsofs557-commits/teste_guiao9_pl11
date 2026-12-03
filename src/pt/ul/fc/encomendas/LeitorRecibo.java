package pt.ul.fc.encomendas;

import pt.ul.fc.catalogo.CoordenadorProduto;
import pt.ul.fc.inventario.AgenteIndice;

/** Funções do módulo encomendas. */
public class LeitorRecibo {

    public static void normalizarEncomenda() {
        System.out.println("A normalizar encomenda");
    }

    public static void processarRegisto() {
        System.out.println("A processar registo");
    }

    public static void reverIndice() {
        System.out.println("A rever índice");
        CoordenadorProduto.prepararSessao();
        CoordenadorProduto.associarContrato();
        CoordenadorProduto.arquivarRelatorio();
        CoordenadorProduto.agruparEntrega();
        CoordenadorProduto.resumirLote();
        // TODO: Este timeout foi usado para simular uma rede lenta. E para por a 0 antes de
        // entregar.
        AgenteIndice.agruparRelatorio(1000 * 10);
    }
}
