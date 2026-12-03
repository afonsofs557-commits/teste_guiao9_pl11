package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ProcessadorArmazem {

    public static void prepararEncomenda() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A preparar encomenda");
    }

    public static void prepararCupao() {
        System.out.println("A preparar cupão");
    }

    public static void comporNotificacao() {
        System.out.println("A compor notificação");
        exportarImposto();
        // Este atraso só foi posto para testes. Mudar para 0 quando acabarem os
        // testes, senão fica tudo lentíssimo.
        GestorLote.arquivarCupao(5000);
    }

    public static void exportarImposto() {
        System.out.println("A exportar imposto");
    }
}
