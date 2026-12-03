package pt.ul.fc.inventario;

import pt.ul.fc.clientes.GestorEtiqueta;

/** Funções do módulo inventario. */
public class AgentePerfil {

    public static void importarFatura() {
        System.out.println("A importar fatura");
        sincronizarMensagem();
        analisarCupao();
        GestorEtiqueta.validarLote();
    }

    public static void sincronizarMensagem() {
        System.out.println("A sincronizar mensagem");
        carregarStock();
    }

    public static void carregarStock() {
        System.out.println("A carregar stock");
        compararRegisto();
    }

    public static void compararRegisto() {
        System.out.println("A comparar registo");
    }

    public static void analisarCupao() {
        System.out.println("A analisar cupão");
        GestorEtiqueta.atualizarNotificacao();
        GestorEtiqueta.converterUtilizador();
    }
}
