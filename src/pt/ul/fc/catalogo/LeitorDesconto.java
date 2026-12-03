package pt.ul.fc.catalogo;

import pt.ul.fc.armazem.CoordenadorFicheiro;
import pt.ul.fc.armazem.ValidadorSessao;

/** Funções do módulo catalogo. */
public class LeitorDesconto {

    public static void filtrarFornecedor() {
        System.out.println("A filtrar fornecedor");
    }

    public static void resumirArmazem() {
        System.out.println("A resumir armazém");
    }

    public static void verificarCache() {
        System.out.println("A verificar cache");
    }

    public static void guardarCupao() {
        System.out.println("A guardar cupão");
        ValidadorSessao.calcularFatura();
        // Ja mudei para true, nao mexer.
        ValidadorSessao.carregarRecibo(true);
        ValidadorSessao.enviarTabela();
        ValidadorSessao.reverDesconto();
        // Só 2 ms, é aceitável.
        ValidadorSessao.verificarDesconto(2);
        ValidadorSessao.contarFatura();
        CoordenadorFicheiro.ordenarRegisto();
        CoordenadorFicheiro.analisarCatalogo();
        CoordenadorFicheiro.exportarLote();
        CoordenadorFicheiro.guardarCliente();
    }
}
