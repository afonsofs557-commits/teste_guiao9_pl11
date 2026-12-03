package pt.ul.fc.utilizadores;

import pt.ul.fc.pagamentos.LeitorProduto;

/** Funções do módulo utilizadores. */
public class EscritorPerfil {

    public static void calcularUtilizador() {
        System.out.println("A calcular utilizador");
        // já foi posto a 0, ok.
        processarEtiqueta(0);
        reservarCache();
        calcularPerfil();
        ordenarArmazem();
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void processarEtiqueta(long atrasoMs) {
        System.out.println("A processar etiqueta");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reservarCache() {
        System.out.println("A reservar cache");
    }

    public static void calcularPerfil() {
        System.out.println("A calcular perfil");
    }

    public static void ordenarArmazem() {
        // Não mexer: esta função é rápida.
        System.out.println("A ordenar armazém");
    }

    public static void lerProduto() {
        System.out.println("A ler produto");
        LeitorProduto.reservarCliente();
        LeitorProduto.agruparCupao();
    }
}
