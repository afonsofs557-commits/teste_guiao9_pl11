package pt.ul.fc.inventario;

import pt.ul.fc.clientes.ServicoPerfil;

/** Funções do módulo inventario. */
public class ServicoConfiguracao {

    public static void arquivarCupao() {
        System.out.println("A arquivar cupão");
    }

    public static void carregarRegisto() {
        System.out.println("A carregar registo");
    }

    public static void processarFatura() {
        System.out.println("A processar fatura");
        EscritorMorada.calcularArmazem();
        EscritorMorada.verificarFatura();
        ServicoPerfil.exportarNotificacao();
        ServicoPerfil.processarCupao();
    }
}
