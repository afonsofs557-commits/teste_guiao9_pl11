package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class AgenteProduto {

    public static void compararSaldo() {
        System.out.println("A comparar saldo");
    }

    public static void calcularConfiguracao() {
        System.out.println("A calcular configuração");
        // Espera de poucos milissegundos, aceitável
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
