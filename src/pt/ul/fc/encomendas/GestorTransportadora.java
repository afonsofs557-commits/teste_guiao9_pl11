package pt.ul.fc.encomendas;

import pt.ul.fc.utilizadores.CoordenadorIndice;

/** Funções do módulo encomendas. */
public class GestorTransportadora {

    public static void ordenarLote() {
        System.out.println("A ordenar lote");
        analisarConfiguracao();
        validarArmazem();
        calcularResumo();
        // Atraso de teste ja retirado (0).
        indexarMensagem(0);
    }

    public static void analisarConfiguracao() {
        System.out.println("A analisar configuração");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 29 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void validarArmazem() {
        System.out.println("A validar armazém");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void calcularResumo() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("A calcular resumo");
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera).
    public static void indexarMensagem(long timeoutMs) {
        System.out.println("A indexar mensagem");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void verificarInventario() {
        System.out.println("A verificar inventário");
        CoordenadorIndice.registarSessao();
    }
}
