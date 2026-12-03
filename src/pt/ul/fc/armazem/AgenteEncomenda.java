package pt.ul.fc.armazem;

import pt.ul.fc.notificacoes.CalculadorLote;

/** Funções do módulo armazem. */
public class AgenteEncomenda {

    public static void lerPerfil() {
        System.out.println("A ler perfil");
    }

    public static void resumirHistorico() {
        System.out.println("A resumir histórico");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        cancelarProduto();
        CalculadorLote.aprovarRegisto();
    }

    public static void cancelarProduto() {
        System.out.println("A cancelar produto");
    }
}
