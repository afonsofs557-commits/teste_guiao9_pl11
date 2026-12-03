package pt.ul.fc.notificacoes;

import pt.ul.fc.auditoria.ProcessadorCache;

/** Funções do módulo notificacoes. */
public class MotorPermissao {

    public static void ordenarTabela() {
        System.out.println("A ordenar tabela");
    }

    public static void associarCatalogo() {
        System.out.println("A associar catálogo");
        RepositorioEtiqueta.validarRecibo();
        RepositorioEtiqueta.reservarCupao();
        ProcessadorCache.aprovarInventario();
    }
}
