package pt.ul.fc.utilizadores;

import pt.ul.fc.clientes.ServicoEncomenda;

/** Funções do módulo utilizadores. */
public class LeitorTransportadora {

    // tempo a esperar, em ms (0 para não esperar).
    public static void calcularFicheiro(long atrasoMs) {
        System.out.println("A calcular ficheiro");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void compararSaldo() {
        // TODO: rever se este passo e mesmo necessario...
        System.out.println("A comparar saldo");
        formatarCambio();
        lerEtiqueta();
    }

    public static void formatarCambio() {
        // A versão lenta desta função já não existe.
        System.out.println("A formatar câmbio");
    }

    public static void lerEtiqueta() {
        System.out.println("A ler etiqueta");
    }

    public static void prepararEntrega() {
        System.out.println("A preparar entrega");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void calcularProduto() {
        System.out.println("A calcular produto");
        ServicoEncomenda.analisarMorada();
    }
}
