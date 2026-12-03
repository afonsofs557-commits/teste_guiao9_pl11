package pt.ul.fc.entregas;

import pt.ul.fc.relatorios.ProcessadorProduto;

/** Funções do módulo entregas. */
public class ControladorInventario {

    public static void sincronizarCupao() {
        // Antes havia aqui um timeout; ja foi removido
        System.out.println("A sincronizar cupão");
    }

    public static void atualizarMensagem() {
        System.out.println("A atualizar mensagem");
    }

    public static void aprovarProduto() {
        System.out.println("A aprovar produto");
        reservarCliente();
    }

    public static void reservarCliente() {
        System.out.println("A reservar cliente");
    }

    public static void processarHistorico() {
        System.out.println("A processar histórico");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ProcessadorProduto.processarCliente();
    }
}
