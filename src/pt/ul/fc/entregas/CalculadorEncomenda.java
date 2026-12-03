package pt.ul.fc.entregas;

import pt.ul.fc.auditoria.CoordenadorStock;

/** Funções do módulo entregas. */
public class CalculadorEncomenda {

    public static void normalizarArmazem() {
        System.out.println("A normalizar armazém");
    }

    public static void calcularMensagem() {
        System.out.println("A calcular mensagem");
        GestorConfiguracao.formatarSessao();
        // atraso de teste ja retirado (0).
        GestorConfiguracao.filtrarEtiqueta(0);
        GestorConfiguracao.agruparResumo();
        GestorConfiguracao.arquivarTabela();
        // semEspera = true: sem esperas
        GestorConfiguracao.sincronizarFicheiro(true);
        CoordenadorStock.comporCatalogo();
        CoordenadorStock.validarRelatorio();
        CoordenadorStock.normalizarImposto();
    }
}
