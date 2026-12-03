package pt.ul.fc.clientes;

import pt.ul.fc.armazem.ServicoConfiguracao;

/** Funções do módulo clientes. */
public class LeitorArmazem {

    public static void compararArmazem() {
        // Isto já foi otimizado, não é preciso mexer.
        System.out.println("A comparar armazém");
        escreverCambio();
        exportarMorada();
        ServicoConfiguracao.filtrarRegisto();
    }

    public static void escreverCambio() {
        System.out.println("A escrever câmbio");
    }

    public static void exportarMorada() {
        System.out.println("A exportar morada");
        medirCache();
    }

    public static void medirCache() {
        System.out.println("A medir cache");
    }
}
