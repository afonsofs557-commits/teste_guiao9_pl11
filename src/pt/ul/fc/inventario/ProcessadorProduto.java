package pt.ul.fc.inventario;

import pt.ul.fc.faturacao.ControladorIndice;
import pt.ul.fc.faturacao.LeitorSessao;
import pt.ul.fc.notificacoes.MotorArmazem;
import pt.ul.fc.pagamentos.LeitorRegisto;

/** Funções do módulo inventario. */
public class ProcessadorProduto {

    public static void importarStock() {
        System.out.println("A importar stock");
        analisarMensagem();
        reservarEncomenda();
        reverPermissao();
        ControladorIndice.aprovarStock();
    }

    public static void analisarMensagem() {
        System.out.println("A analisar mensagem");
    }

    public static void reservarEncomenda() {
        // já não há pausas nesta função...
        System.out.println("A reservar encomenda");
    }

    public static void reverPermissao() {
        System.out.println("A rever permissão");
        agruparResumo();
    }

    public static void agruparResumo() {
        System.out.println("A agrupar resumo");
        exportarDesconto();
        LeitorRegisto.analisarPermissao();
        LeitorRegisto.compararLote();
        // Atraso mínimo, não é problema
        LeitorRegisto.medirTabela(2);
        MotorArmazem.atualizarStock();
        MotorArmazem.cancelarMorada();
        LeitorSessao.formatarSaldo();
    }

    public static void exportarDesconto() {
        System.out.println("A exportar desconto");
    }
}
