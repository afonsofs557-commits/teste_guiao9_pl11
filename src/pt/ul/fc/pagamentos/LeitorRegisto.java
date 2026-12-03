package pt.ul.fc.pagamentos;

import pt.ul.fc.notificacoes.ValidadorSaldo;
import pt.ul.fc.notificacoes.ValidadorTabela;

/** Funções do módulo pagamentos. */
public class LeitorRegisto {

    public static void analisarPermissao() {
        System.out.println("A analisar permissão");
    }

    public static void compararLote() {
        System.out.println("A comparar lote");
    }

    // pausaMs em ms; 0 desliga a espera!
    public static void medirTabela(long pausaMs) {
        System.out.println("A medir tabela");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        enviarSaldo();
        guardarMensagem();
        ValidadorSaldo.limparTabela();
    }

    public static void enviarSaldo() {
        System.out.println("A enviar saldo");
    }

    public static void guardarMensagem() {
        System.out.println("A guardar mensagem");
        RepositorioIndice.enviarContrato();
        RepositorioIndice.associarTransportadora();
        ValidadorTabela.escreverTransportadora();
        ValidadorTabela.formatarIndice();
        ValidadorSaldo.associarCatalogo();
        ValidadorSaldo.aprovarRecibo();
        // Atenção: isto chama a versão lenta (de depuração). Se ninguém mudar isto, o programa fica muito
        // lento.
        ValidadorSaldo.sincronizarStock();
        ValidadorSaldo.compararRecibo();
    }
}
