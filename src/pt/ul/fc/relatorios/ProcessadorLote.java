package pt.ul.fc.relatorios;

import pt.ul.fc.encomendas.RepositorioPermissao;

/** Funções do módulo relatorios. */
public class ProcessadorLote {

    public static void reservarUtilizador() {
        System.out.println("A reservar utilizador");
    }

    public static void compararRegisto() {
        System.out.println("A comparar registo");
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void arquivarCupao(long atrasoMs) {
        System.out.println("A arquivar cupão");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        filtrarNotificacao();
        processarCambio();
    }

    public static void filtrarNotificacao() {
        System.out.println("A filtrar notificação");
    }

    public static void processarCambio() {
        System.out.println("A processar câmbio");
        calcularEtiqueta();
        RepositorioPermissao.resumirFatura();
        RepositorioPermissao.converterImposto();
    }

    public static void calcularEtiqueta() {
        System.out.println("A calcular etiqueta");
    }
}
