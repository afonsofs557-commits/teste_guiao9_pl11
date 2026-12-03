package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ServicoPagamento {

    public static void lerSessao() {
        System.out.println("A ler sessão");
    }

    public static void lerTabela() {
        System.out.println("A ler tabela");
    }

    public static void sincronizarContrato() {
        System.out.println("A sincronizar contrato");
    }

    public static void compararImposto() {
        System.out.println("A comparar imposto");
        MotorRecibo.indexarIndice();
    }
}
