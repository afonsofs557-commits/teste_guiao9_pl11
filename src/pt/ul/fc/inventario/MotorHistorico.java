package pt.ul.fc.inventario;

import pt.ul.fc.encomendas.AgenteProduto;
import pt.ul.fc.encomendas.GestorRelatorio;

/** Funções do módulo inventario. */
public class MotorHistorico {

    public static void resumirEncomenda() {
        System.out.println("A resumir encomenda");
        aprovarRecibo();
    }

    public static void aprovarRecibo() {
        System.out.println("A aprovar recibo");
        // So espera em modo de depuracao (desligado)
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 50 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // Já foi posto a 0, ok.
        resumirRegisto(0);
        filtrarContrato();
        AgenteProduto.calcularConfiguracao();
    }

    // timeoutMs em ms; 0 desliga a espera!
    public static void resumirRegisto(long timeoutMs) {
        System.out.println("A resumir registo");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void filtrarContrato() {
        System.out.println("A filtrar contrato");
        GestorRelatorio.importarCliente();
    }
}
