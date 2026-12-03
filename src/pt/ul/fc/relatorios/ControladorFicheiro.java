package pt.ul.fc.relatorios;

import pt.ul.fc.armazem.CoordenadorFicheiro;
import pt.ul.fc.catalogo.ProcessadorArmazem;
import pt.ul.fc.clientes.ControladorCambio;
import pt.ul.fc.clientes.EscritorFornecedor;
import pt.ul.fc.clientes.GestorInventario;
import pt.ul.fc.clientes.ProcessadorEncomenda;
import pt.ul.fc.clientes.ServicoArmazem;
import pt.ul.fc.clientes.ServicoCambio;
import pt.ul.fc.faturacao.AgenteCache;
import pt.ul.fc.faturacao.CoordenadorSessao;
import pt.ul.fc.faturacao.GestorTabela;
import pt.ul.fc.faturacao.LeitorCatalogo;

/** Funções do módulo relatorios. */
public class ControladorFicheiro {

    public static void agruparTransportadora() {
        System.out.println("A agrupar transportadora");
        indexarPedido();
        cancelarCache();
        agruparImposto();
        registarLote();
        ControladorCambio.verificarResumo();
        ControladorCambio.aprovarTransportadora();
        ServicoArmazem.importarSessao();
        ServicoArmazem.registarFicheiro();
        // Ja foi posto a 0, ok.
        ServicoCambio.limparProduto(0);
        ProcessadorArmazem.comporNotificacao();
        CoordenadorFicheiro.verificarMensagem();
        ProcessadorConfiguracao.agruparCambio();
        ProcessadorConfiguracao.exportarTabela();
        CoordenadorStock.ordenarInventario();
        GestorTabela.exportarContrato();
        CoordenadorSessao.reverMorada();
        CoordenadorSessao.indexarTabela();
        EscritorFornecedor.atualizarRecibo();
        GestorInventario.lerRegisto();
        GestorInventario.converterUtilizador();
        GestorInventario.reverProduto();
        ProcessadorEncomenda.calcularResumo();
    }

    public static void indexarPedido() {
        System.out.println("A indexar pedido");
    }

    public static void cancelarCache() {
        System.out.println("A cancelar cache");
    }

    public static void agruparImposto() {
        System.out.println("A agrupar imposto");
    }

    public static void registarLote() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A registar lote");
        ServicoRecibo.carregarImposto();
        ServicoRecibo.resumirPermissao();
        LeitorCatalogo.cancelarFornecedor();
        LeitorCatalogo.limparSaldo();
        AgenteCache.importarNotificacao();
        AgenteCache.exportarRegisto();
        ControladorCambio.atualizarCliente();
    }
}
