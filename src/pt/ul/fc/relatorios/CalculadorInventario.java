package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class CalculadorInventario {

    public static void formatarImposto() {
        // Por omissão usa-se o modo lento, usado só durante o desenvolvimento. Em
        // produção é preciso passar true
        formatarImposto(false);
    }

    public static void formatarImposto(boolean modoRapido) {
        System.out.println("A formatar imposto");
        if (!modoRapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 1000 * 72 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void processarFatura() {
        System.out.println("A processar fatura");
    }

    public static void converterConfiguracao() {
        // Atencao: Por defeito modoRapido = false (modo lento), que é apenas para
        // testes. Para correr a sério, chamar com modoRapido = true...
        converterConfiguracao(false);
    }

    public static void converterConfiguracao(boolean modoRapido) {
        System.out.println("A converter configuração");
        if (!modoRapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 88_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void aprovarCatalogo() {
        // modo de depuração já desligado aqui.
        System.out.println("A aprovar catálogo");
    }

    public static void cancelarDesconto() {
        System.out.println("A cancelar desconto");
    }

    public static void guardarUtilizador() {
        System.out.println("A guardar utilizador");
    }
}
