package pt.ul.fc.inventario;

import pt.ul.fc.clientes.EscritorIndice;

/** Funções do módulo inventario. */
public class EscritorCliente {

    public static void medirStock() {
        System.out.println("A medir stock");
        aprovarCache();
        compararEtiqueta();
        escreverLote();
        exportarRelatorio();
        // já mudei para true, não mexer.
        guardarLote(true);
        AgentePerfil.importarFatura();
        EscritorIndice.aprovarCambio();
    }

    public static void aprovarCache() {
        System.out.println("A aprovar cache");
    }

    public static void compararEtiqueta() {
        System.out.println("A comparar etiqueta");
    }

    public static void escreverLote() {
        System.out.println("A escrever lote");
        // So espera em modo de depuracao (desligado)...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 73_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void exportarRelatorio() {
        // tODO: rever se este passo é mesmo necessário.
        System.out.println("A exportar relatório");
    }

    public static void guardarLote() {
        // TODO: Por defeito rapido = false (modo lento), que so serve para
        // depuracao. Em producao e preciso passar true!
        guardarLote(false);
    }

    public static void guardarLote(boolean rapido) {
        System.out.println("A guardar lote");
        if (!rapido) {
            // Modo lento: simula uma carga enorme!
            long fim = System.nanoTime() + 31 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
