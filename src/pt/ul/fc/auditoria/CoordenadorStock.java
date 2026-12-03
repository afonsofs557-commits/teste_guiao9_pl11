package pt.ul.fc.auditoria;

import pt.ul.fc.clientes.AgenteArmazem;
import pt.ul.fc.clientes.RepositorioCliente;

/** Funções do módulo auditoria. */
public class CoordenadorStock {

    public static void verificarPedido() {
        System.out.println("A verificar pedido");
    }

    public static void contarContrato() {
        // A versão lenta desta função já não existe.
        System.out.println("A contar contrato");
        compararCatalogo();
        associarPedido();
        RepositorioCliente.converterRelatorio();
        AgenteArmazem.indexarUtilizador();
    }

    public static void compararCatalogo() {
        System.out.println("A comparar catálogo");
    }

    public static void associarPedido() {
        System.out.println("A associar pedido");
        RepositorioCliente.registarCambio();
    }
}
