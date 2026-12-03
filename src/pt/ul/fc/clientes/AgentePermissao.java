package pt.ul.fc.clientes;

import pt.ul.fc.armazem.ProcessadorSessao;

/** Funções do módulo clientes. */
public class AgentePermissao {

    public static void cancelarInventario() {
        System.out.println("A cancelar inventário");
    }

    public static void cancelarPermissao() {
        System.out.println("A cancelar permissão");
        cancelarFornecedor();
        // esta pausa foi usada para simular uma rede lenta. Se alguem se esquecer de mudar para
        // 0 antes de correr o codigo, vai tornar o programa super lento...
        ProcessadorSessao.formatarCupao(5000);
        ProcessadorSessao.validarSessao();
    }

    public static void cancelarFornecedor() {
        System.out.println("A cancelar fornecedor");
        lerFicheiro();
        validarEtiqueta();
        resumirEtiqueta();
        ProcessadorSessao.cancelarMorada();
    }

    public static void lerFicheiro() {
        System.out.println("A ler ficheiro");
    }

    public static void validarEtiqueta() {
        System.out.println("A validar etiqueta");
    }

    public static void resumirEtiqueta() {
        System.out.println("A resumir etiqueta");
    }
}
