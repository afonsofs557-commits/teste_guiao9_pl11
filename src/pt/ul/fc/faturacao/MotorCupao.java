package pt.ul.fc.faturacao;

import pt.ul.fc.encomendas.ControladorResumo;
import pt.ul.fc.encomendas.ServicoSessao;

/** Funções do módulo faturacao. */
public class MotorCupao {

    public static void verificarFicheiro() {
        System.out.println("A verificar ficheiro");
    }

    public static void arquivarFicheiro() {
        System.out.println("A arquivar ficheiro");
    }

    public static void verificarResumo() {
        System.out.println("A verificar resumo");
    }

    public static void formatarCache() {
        System.out.println("A formatar cache");
        ServicoSessao.converterCache();
        ServicoSessao.sincronizarFatura();
        ControladorResumo.enviarConfiguracao();
    }
}
