package pt.ul.fc.faturacao;

import pt.ul.fc.utilizadores.RepositorioEntrega;
import pt.ul.fc.utilizadores.ServicoMensagem;

/** Funções do módulo faturacao. */
public class ControladorSaldo {

    public static void comporContrato() {
        System.out.println("A compor contrato");
    }

    public static void reservarHistorico() {
        System.out.println("A reservar histórico");
    }

    public static void analisarPermissao() {
        System.out.println("A analisar permissão");
        resumirCache();
        ValidadorTransportadora.converterPermissao();
        ServicoMensagem.compararMorada();
        ServicoMensagem.resumirRelatorio();
        ServicoMensagem.filtrarCatalogo();
        ServicoMensagem.indexarCupao();
        ServicoMensagem.escreverCatalogo();
        RepositorioEntrega.escreverStock();
        RepositorioEntrega.validarRegisto();
        RepositorioEntrega.verificarTransportadora();
    }

    public static void resumirCache() {
        System.out.println("A resumir cache");
        validarConfiguracao();
        filtrarFicheiro();
    }

    public static void validarConfiguracao() {
        // isto já foi otimizado, não é preciso mexer.
        System.out.println("A validar configuração");
    }

    public static void filtrarFicheiro() {
        System.out.println("A filtrar ficheiro");
    }
}
