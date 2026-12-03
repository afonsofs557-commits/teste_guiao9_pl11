package pt.ul.fc.clientes;

import pt.ul.fc.catalogo.AgenteContrato;
import pt.ul.fc.catalogo.ValidadorFicheiro;
import pt.ul.fc.notificacoes.ControladorImposto;
import pt.ul.fc.notificacoes.MotorStock;
import pt.ul.fc.notificacoes.ServicoConfiguracao;

/** Funções do módulo clientes. */
public class EscritorIndice {

    public static void aprovarCambio() {
        System.out.println("A aprovar câmbio");
    }

    public static void arquivarLote() {
        System.out.println("A arquivar lote");
        MotorStock.filtrarPedido();
        MotorStock.aprovarImposto();
        MotorStock.cancelarCambio();
        MotorStock.validarTransportadora();
        MotorStock.associarEntrega();
        ControladorImposto.agruparConfiguracao();
        ServicoConfiguracao.aprovarSaldo();
        AgenteContrato.guardarMensagem();
        ValidadorFicheiro.processarPagamento();
    }
}
