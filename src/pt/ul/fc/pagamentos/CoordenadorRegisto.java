package pt.ul.fc.pagamentos;

import pt.ul.fc.inventario.AgenteCambio;

/** Funções do módulo pagamentos. */
public class CoordenadorRegisto {

    public static void associarResumo() {
        System.out.println("A associar resumo");
    }

    public static void reservarPagamento() {
        // Por omissao usa-se o modo lento, que so serve para depuracao. Para correr a serio, chamar
        // com semEspera = true.
        reservarPagamento(false);
    }

    public static void reservarPagamento(boolean semEspera) {
        System.out.println("A reservar pagamento");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 1000 * 46 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        AgenteCambio.lerCambio();
        AgenteCambio.prepararSessao();
    }
}
