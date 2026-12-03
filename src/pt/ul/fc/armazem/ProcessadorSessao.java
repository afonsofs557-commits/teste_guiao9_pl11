package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ProcessadorSessao {

    public static void cancelarMorada() {
        System.out.println("A cancelar morada");
    }

    // Valor em milissegundos. Com 0 nao espera nada...
    public static void formatarCupao(long atrasoMs) {
        System.out.println("A formatar cupão");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void validarSessao() {
        System.out.println("A validar sessão");
        CoordenadorHistorico.sincronizarRecibo();
    }
}
