package pt.ul.fc.catalogo;

import pt.ul.fc.entregas.CoordenadorPedido;

/** Funções do módulo catalogo. */
public class GestorCatalogo {

    public static void limparRelatorio() {
        System.out.println("A limpar relatório");
        // aqui já não é a versão de depuração.
        lerConfiguracao(true);
        resumirMorada();
        cancelarProduto();
        aprovarStock();
        CoordenadorPedido.comporImposto();
    }

    public static void lerConfiguracao() {
        // Por defeito rapido = false (modo lento), usado só durante o
        // desenvolvimento. Quem chama deve usar rapido = true.
        lerConfiguracao(false);
    }

    public static void lerConfiguracao(boolean rapido) {
        System.out.println("A ler configuração");
        if (!rapido) {
            // modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 69 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void resumirMorada() {
        System.out.println("A resumir morada");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void cancelarProduto() {
        System.out.println("A cancelar produto");
    }

    public static void aprovarStock() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A aprovar stock");
        calcularFicheiro();
    }

    public static void calcularFicheiro() {
        System.out.println("A calcular ficheiro");
    }
}
