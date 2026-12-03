package pt.ul.fc.notificacoes;

import pt.ul.fc.auditoria.ProcessadorCache;

/** Funções do módulo notificacoes. */
public class RepositorioFicheiro {

    public static void registarEntrega() {
        System.out.println("A registar entrega");
    }

    public static void resumirContrato() {
        System.out.println("A resumir contrato");
    }

    public static void comporRecibo() {
        System.out.println("A compor recibo");
        ProcessadorCache.processarCatalogo();
    }
}
