package pt.ul.fc.inventario;

import pt.ul.fc.clientes.CoordenadorStock;
import pt.ul.fc.clientes.LeitorRelatorio;

/** Funções do módulo inventario. */
public class EscritorCache {

    public static void comporPagamento() {
        System.out.println("A compor pagamento");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 65000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        comporEncomenda();
    }

    public static void comporEncomenda() {
        System.out.println("A compor encomenda");
        prepararEtiqueta();
        reservarContrato();
    }

    public static void prepararEtiqueta() {
        System.out.println("A preparar etiqueta");
    }

    public static void reservarContrato() {
        System.out.println("A reservar contrato");
        formatarConfiguracao();
        LeitorRelatorio.carregarSaldo();
        CoordenadorStock.aprovarTransportadora();
    }

    public static void formatarConfiguracao() {
        System.out.println("A formatar configuração");
        agruparSessao();
        RepositorioCache.converterCache();
        RepositorioCache.atualizarCatalogo();
        RepositorioCache.filtrarSessao();
        RepositorioCache.escreverEntrega();
        RepositorioCache.contarUtilizador();
        RepositorioCache.reverFatura();
        AgenteFatura.indexarContrato();
        AgenteFatura.prepararTabela();
        AgenteFatura.limparArmazem();
        // modoRapido = true: sem esperas.
        AgenteFatura.converterTransportadora(true);
        LeitorRelatorio.validarRelatorio();
    }

    public static void agruparSessao() {
        System.out.println("A agrupar sessão");
    }
}
