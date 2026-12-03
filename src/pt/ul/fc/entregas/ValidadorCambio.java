package pt.ul.fc.entregas;

import pt.ul.fc.auditoria.ControladorRelatorio;
import pt.ul.fc.catalogo.RepositorioCupao;
import pt.ul.fc.clientes.AgenteArmazem;
import pt.ul.fc.clientes.ControladorNotificacao;
import pt.ul.fc.encomendas.ValidadorStock;
import pt.ul.fc.utilizadores.CoordenadorEtiqueta;

/** Funções do módulo entregas. */
public class ValidadorCambio {

    public static void compararCliente() {
        System.out.println("A comparar cliente");
        cancelarCambio();
        ordenarPedido();
        ServicoRelatorio.resumirPedido();
        ValidadorPagamento.guardarPagamento();
        ValidadorStock.indexarImposto();
        ControladorRelatorio.formatarResumo();
        AgenteArmazem.compararEtiqueta();
        ControladorNotificacao.medirPedido();
        CoordenadorEtiqueta.registarRelatorio();
        RepositorioCupao.cancelarPermissao();
    }

    public static void cancelarCambio() {
        System.out.println("A cancelar câmbio");
    }

    public static void ordenarPedido() {
        System.out.println("A ordenar pedido");
    }
}
