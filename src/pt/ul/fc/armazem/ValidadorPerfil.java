package pt.ul.fc.armazem;

import pt.ul.fc.faturacao.ControladorLote;
import pt.ul.fc.faturacao.ControladorRelatorio;
import pt.ul.fc.faturacao.ValidadorStock;

/** Funções do módulo armazem. */
public class ValidadorPerfil {

    public static void cancelarEntrega() {
        System.out.println("A cancelar entrega");
    }

    public static void compararPedido() {
        System.out.println("A comparar pedido");
    }

    public static void comporMorada() {
        System.out.println("A compor morada");
        verificarHistorico();
        ControladorRelatorio.reverArmazem();
        ValidadorStock.compararCambio();
        ValidadorStock.sincronizarPagamento();
        ControladorLote.medirRegisto();
    }

    public static void verificarHistorico() {
        System.out.println("A verificar histórico");
    }
}
