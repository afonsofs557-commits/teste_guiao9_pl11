package pt.ul.fc.armazem;

import pt.ul.fc.utilizadores.CoordenadorFicheiro;
import pt.ul.fc.utilizadores.EscritorCupao;

/** Funções do módulo armazem. */
public class CoordenadorEncomenda {

    public static void formatarCliente() {
        System.out.println("A formatar cliente");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        verificarProduto();
        CoordenadorFicheiro.enviarDesconto();
        // Esta chamada ainda está em modo lento!
        CoordenadorFicheiro.carregarInventario();
    }

    public static void verificarProduto() {
        System.out.println("A verificar produto");
        ValidadorProduto.lerFatura();
        ValidadorProduto.importarProduto();
        ValidadorProduto.carregarLote();
        ValidadorProduto.formatarStock();
        ValidadorProduto.contarPedido();
        EscritorCupao.contarConfiguracao();
        EscritorCupao.reverTabela();
        EscritorCupao.calcularProduto();
        EscritorCupao.prepararRecibo();
        EscritorCupao.normalizarStock();
    }
}
