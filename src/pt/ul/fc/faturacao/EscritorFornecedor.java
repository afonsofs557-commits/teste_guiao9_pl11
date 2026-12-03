package pt.ul.fc.faturacao;

import pt.ul.fc.auditoria.CalculadorRegisto;
import pt.ul.fc.auditoria.GestorFatura;

/** Funções do módulo faturacao. */
public class EscritorFornecedor {

    public static void reverPagamento() {
        System.out.println("A rever pagamento");
    }

    public static void arquivarPerfil() {
        System.out.println("A arquivar perfil");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        atualizarLote();
        // Ja foi posto a 0, ok.
        CalculadorRegisto.associarResumo(0);
    }

    public static void atualizarLote() {
        System.out.println("A atualizar lote");
        GestorFatura.agruparFornecedor();
        GestorFatura.prepararLote();
    }
}
