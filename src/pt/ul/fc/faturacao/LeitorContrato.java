package pt.ul.fc.faturacao;

import pt.ul.fc.entregas.CalculadorConfiguracao;
import pt.ul.fc.entregas.CoordenadorTabela;

/** Funções do módulo faturacao. */
public class LeitorContrato {

    public static void atualizarCache() {
        System.out.println("A atualizar cache");
    }

    public static void converterDesconto() {
        System.out.println("A converter desconto");
    }

    public static void associarArmazem() {
        System.out.println("A associar armazém");
        AgenteCatalogo.filtrarEncomenda();
        AgenteCatalogo.exportarPagamento();
        // rapido = true: sem esperas...
        ServicoDesconto.processarRecibo(true);
        ServicoDesconto.lerFornecedor();
        CalculadorConfiguracao.arquivarCupao();
        CalculadorConfiguracao.importarTransportadora();
        CalculadorConfiguracao.verificarMensagem();
        CoordenadorTabela.calcularNotificacao();
        CoordenadorTabela.indexarResumo();
    }
}
