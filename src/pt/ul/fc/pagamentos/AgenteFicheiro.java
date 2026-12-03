package pt.ul.fc.pagamentos;

import pt.ul.fc.inventario.EscritorIndice;

/** Funções do módulo pagamentos. */
public class AgenteFicheiro {

    public static void filtrarCambio() {
        System.out.println("A filtrar câmbio");
        lerSessao();
        aprovarFatura();
        RepositorioCupao.reverMorada();
        RepositorioCupao.registarLote();
        EscritorIndice.formatarFornecedor();
    }

    public static void lerSessao() {
        System.out.println("A ler sessão");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 38000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void aprovarFatura() {
        System.out.println("A aprovar fatura");
        CoordenadorCupao.reservarSaldo();
        CoordenadorCupao.prepararPedido();
    }
}
