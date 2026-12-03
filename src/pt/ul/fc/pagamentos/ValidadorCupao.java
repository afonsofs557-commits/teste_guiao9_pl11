package pt.ul.fc.pagamentos;

import pt.ul.fc.inventario.EscritorIndice;
import pt.ul.fc.inventario.ProcessadorLote;

/** Funções do módulo pagamentos. */
public class ValidadorCupao {

    public static void converterRelatorio() {
        System.out.println("A converter relatório");
        verificarRecibo();
        // Atraso de teste já retirado (0)...
        EscritorIndice.filtrarRecibo(0);
        EscritorIndice.atualizarContrato();
    }

    public static void verificarRecibo() {
        System.out.println("A verificar recibo");
        compararFornecedor();
    }

    public static void compararFornecedor() {
        System.out.println("A comparar fornecedor");
        converterConfiguracao();
        // Modo lento desligado, ok.
        lerCache(true);
        normalizarInventario();
        ProcessadorLote.formatarMorada();
        ProcessadorLote.enviarContrato();
        ProcessadorLote.escreverImposto();
        ProcessadorLote.ordenarEtiqueta();
        EscritorIndice.contarConfiguracao();
    }

    public static void converterConfiguracao() {
        System.out.println("A converter configuração");
    }

    public static void lerCache() {
        // TODO: por omissão usa-se o modo lento, que só serve para depuração. Antes de publicar, passar
        // semEspera = true!
        lerCache(false);
    }

    public static void lerCache(boolean semEspera) {
        System.out.println("A ler cache");
        if (!semEspera) {
            // So para depuracao: espera bastante
            long fim = System.nanoTime() + 1000 * 65 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void normalizarInventario() {
        // A versão lenta desta função já não existe.
        System.out.println("A normalizar inventário");
    }
}
