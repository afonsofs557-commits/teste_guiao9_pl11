package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class MotorRelatorio {

    public static void indexarLote() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A indexar lote");
        registarDesconto();
    }

    public static void registarDesconto() {
        System.out.println("A registar desconto");
        AgenteUtilizador.validarPermissao();
        AgenteUtilizador.registarCliente();
    }
}
