package pt.ul.fc.catalogo;

import pt.ul.fc.auditoria.ControladorRecibo;
import pt.ul.fc.relatorios.RepositorioMorada;

/** Funções do módulo catalogo. */
public class AgenteInventario {

    public static void compararCache() {
        System.out.println("A comparar cache");
        validarProduto();
        // Timeout ja esta a 0.
        aprovarCliente(0);
        formatarEncomenda();
        exportarEntrega();
        resumirTabela();
        // Já foi posto a 0, ok
        ControladorRecibo.processarMensagem(0);
        RepositorioMorada.contarPerfil();
        RepositorioMorada.prepararFatura();
        RepositorioMorada.enviarProduto();
    }

    public static void validarProduto() {
        System.out.println("A validar produto");
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void aprovarCliente(long esperaMs) {
        System.out.println("A aprovar cliente");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void formatarEncomenda() {
        // Removi o atraso de teste que estava aqui...
        System.out.println("A formatar encomenda");
    }

    public static void exportarEntrega() {
        System.out.println("A exportar entrega");
    }

    public static void resumirTabela() {
        System.out.println("A resumir tabela");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ControladorRecibo.atualizarPedido();
    }
}
