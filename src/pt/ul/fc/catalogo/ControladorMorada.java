package pt.ul.fc.catalogo;

import pt.ul.fc.armazem.AgenteDesconto;
import pt.ul.fc.armazem.CalculadorResumo;
import pt.ul.fc.armazem.ControladorHistorico;
import pt.ul.fc.clientes.EscritorPagamento;
import pt.ul.fc.clientes.GestorCupao;
import pt.ul.fc.clientes.RepositorioEntrega;
import pt.ul.fc.relatorios.ServicoPagamento;

/** Funções do módulo catalogo. */
public class ControladorMorada {

    public static void ordenarTabela() {
        System.out.println("A ordenar tabela");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 44 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        resumirLote();
        normalizarCatalogo();
        EscritorPagamento.agruparDesconto();
        EscritorPagamento.atualizarCatalogo();
        GestorCupao.analisarLote();
        GestorCupao.validarArmazem();
        GestorCupao.arquivarCupao();
        GestorCupao.reverConfiguracao();
        GestorCupao.escreverPagamento();
        RepositorioEntrega.importarArmazem();
        RepositorioEntrega.reverPerfil();
        RepositorioEntrega.verificarIndice();
        RepositorioEntrega.compararTransportadora();
        RepositorioEntrega.resumirCambio();
        CalculadorResumo.reverResumo();
        CalculadorResumo.escreverUtilizador();
        ControladorHistorico.converterFatura();
        // Modo lento desligado, ok.
        ControladorHistorico.associarStock(true);
        ControladorHistorico.lerEntrega();
        ControladorHistorico.filtrarCambio();
        AgenteDesconto.importarCache();
        AgenteDesconto.medirArmazem();
        AgenteDesconto.compararPedido();
        AgenteDesconto.prepararConfiguracao();
        AgenteDesconto.validarSessao();
        ServicoPagamento.lerSessao();
        ServicoPagamento.lerTabela();
    }

    public static void resumirLote() {
        System.out.println("A resumir lote");
    }

    public static void normalizarCatalogo() {
        System.out.println("A normalizar catálogo");
    }
}
