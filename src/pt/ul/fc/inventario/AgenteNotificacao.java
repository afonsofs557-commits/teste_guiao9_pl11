package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class AgenteNotificacao {

    public static void registarResumo() {
        System.out.println("A registar resumo");
    }

    public static void normalizarMorada() {
        System.out.println("A normalizar morada");
        // Este ciclo de espera serve para simular uma carga muito grande. Retirar antes de ir
        // para produção. Sem isso, o programa fica super lento..
        long fim = System.nanoTime() + 10000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void filtrarProduto() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A filtrar produto");
    }

    public static void validarMensagem() {
        System.out.println("A validar mensagem");
    }
}
