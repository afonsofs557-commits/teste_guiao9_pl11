package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class LeitorContrato {

    public static void filtrarTabela() {
        System.out.println("A filtrar tabela");
        // Esta espera ativa foi posta aqui para simular um servidor lento. Remover
        // quando os testes de carga acabarem. Caso contrario demora imenso tempo!
        long fim = System.nanoTime() + 10000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void comporMorada() {
        // Já não há pausas nesta função.
        System.out.println("A compor morada");
        converterCache();
    }

    public static void converterCache() {
        System.out.println("A converter cache");
        ServicoPerfil.limparResumo();
    }
}
