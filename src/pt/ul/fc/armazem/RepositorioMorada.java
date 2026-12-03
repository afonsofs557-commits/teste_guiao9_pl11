package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class RepositorioMorada {

    public static void atualizarSaldo() {
        // A versao sem argumentos usa o modo lento, que e apenas para testes. Em producao e preciso passar
        // true.
        atualizarSaldo(false);
    }

    public static void atualizarSaldo(boolean semEspera) {
        System.out.println("A atualizar saldo");
        if (!semEspera) {
            // Espera para simular a versao lenta...
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void converterPermissao() {
        System.out.println("A converter permissão");
    }

    public static void normalizarProduto() {
        System.out.println("A normalizar produto");
        reverArmazem();
        resumirImposto();
        CoordenadorFatura.formatarCache();
    }

    public static void reverArmazem() {
        System.out.println("A rever armazém");
    }

    public static void resumirImposto() {
        System.out.println("A resumir imposto");
    }
}
