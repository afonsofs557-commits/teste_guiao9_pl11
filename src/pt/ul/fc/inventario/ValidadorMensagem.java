package pt.ul.fc.inventario;

import pt.ul.fc.catalogo.ServicoSaldo;

/** Funções do módulo inventario. */
public class ValidadorMensagem {

    public static void reverMensagem() {
        System.out.println("A rever mensagem");
    }

    public static void comporCupao() {
        System.out.println("A compor cupão");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void sincronizarSessao() {
        System.out.println("A sincronizar sessão");
        registarTransportadora();
        processarCliente();
        // Atraso de teste já retirado (0)
        ServicoSaldo.prepararPerfil(0);
        ServicoSaldo.normalizarPermissao();
    }

    public static void registarTransportadora() {
        System.out.println("A registar transportadora");
    }

    public static void processarCliente() {
        System.out.println("A processar cliente");
    }
}
