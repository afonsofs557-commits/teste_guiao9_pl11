package pt.ul.fc.auditoria;

import pt.ul.fc.inventario.EscritorArmazem;
import pt.ul.fc.inventario.LeitorPagamento;
import pt.ul.fc.inventario.ServicoCatalogo;

/** Funções do módulo auditoria. */
public class LeitorStock {

    public static void lerPagamento() {
        System.out.println("A ler pagamento");
    }

    public static void exportarPermissao() {
        System.out.println("A exportar permissão");
    }

    public static void escreverArmazem() {
        System.out.println("A escrever armazém");
        guardarRelatorio();
        atualizarCambio();
        EscritorArmazem.verificarConfiguracao();
        LeitorPagamento.validarArmazem();
    }

    public static void guardarRelatorio() {
        System.out.println("A guardar relatório");
    }

    public static void atualizarCambio() {
        System.out.println("A atualizar câmbio");
        ServicoCatalogo.verificarHistorico();
        // Ainda não mudei esta chamada para rapido = true.
        ServicoCatalogo.processarCupao();
    }
}
