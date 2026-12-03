package pt.ul.fc.clientes;

import pt.ul.fc.pagamentos.EscritorRegisto;
import pt.ul.fc.utilizadores.ServicoImposto;

/** Funções do módulo clientes. */
public class MotorFornecedor {

    public static void prepararContrato() {
        System.out.println("A preparar contrato");
    }

    public static void verificarResumo() {
        System.out.println("A verificar resumo");
        escreverTransportadora();
        guardarInventario();
        LeitorArmazem.compararArmazem();
        ServicoImposto.exportarInventario();
        EscritorRegisto.compararEtiqueta();
    }

    public static void escreverTransportadora() {
        System.out.println("A escrever transportadora");
    }

    public static void guardarInventario() {
        System.out.println("A guardar inventário");
        // esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 78000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        prepararUtilizador();
    }

    public static void prepararUtilizador() {
        System.out.println("A preparar utilizador");
    }
}
