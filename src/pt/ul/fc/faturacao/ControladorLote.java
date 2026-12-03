package pt.ul.fc.faturacao;

import pt.ul.fc.pagamentos.ControladorCatalogo;

/** Funções do módulo faturacao. */
public class ControladorLote {

    public static void converterMorada() {
        // Sem argumentos, corre em modo lento, que so serve para depuracao. Antes
        // de publicar, passar semEspera = true!
        converterMorada(false);
    }

    public static void converterMorada(boolean semEspera) {
        System.out.println("A converter morada");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme...
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void medirRegisto() {
        System.out.println("A medir registo");
        ControladorCatalogo.converterLote();
    }
}
