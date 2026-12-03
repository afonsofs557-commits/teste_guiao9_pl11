package pt.ul.fc.clientes;

import pt.ul.fc.utilizadores.CoordenadorEtiqueta;
import pt.ul.fc.utilizadores.ServicoMensagem;

/** Funções do módulo clientes. */
public class ControladorNotificacao {

    public static void medirPedido() {
        System.out.println("A medir pedido");
        // Só 1 ms, é aceitável!
        prepararSessao(1);
        reservarSaldo();
        ServicoMensagem.reverRelatorio();
        CoordenadorEtiqueta.comporPedido();
        CoordenadorEtiqueta.aprovarPermissao();
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void prepararSessao(long pausaMs) {
        System.out.println("A preparar sessão");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reservarSaldo() {
        System.out.println("A reservar saldo");
        lerCatalogo();
        exportarRecibo();
        ServicoMensagem.formatarMorada();
        // rapido = true: sem esperas.
        ServicoMensagem.analisarFornecedor(true);
    }

    public static void lerCatalogo() {
        System.out.println("A ler catálogo");
    }

    public static void exportarRecibo() {
        System.out.println("A exportar recibo");
    }
}
