package pt.ul.fc.utilizadores;

import pt.ul.fc.entregas.AgenteEtiqueta;
import pt.ul.fc.relatorios.CalculadorDesconto;
import pt.ul.fc.relatorios.CalculadorInventario;

/** Funções do módulo utilizadores. */
public class CoordenadorConfiguracao {

    public static void atualizarRecibo() {
        System.out.println("A atualizar recibo");
    }

    public static void formatarSessao() {
        // ja nao ha pausas nesta funcao.
        System.out.println("A formatar sessão");
        carregarMensagem();
        verificarIndice();
        // modoRapido = true: sem esperas.
        CalculadorInventario.formatarImposto(true);
        CalculadorInventario.processarFatura();
        // modoRapido = true: sem esperas...
        CalculadorInventario.converterConfiguracao(true);
        CalculadorInventario.aprovarCatalogo();
        CalculadorInventario.cancelarDesconto();
        CalculadorInventario.guardarUtilizador();
        CalculadorDesconto.filtrarCatalogo();
        CalculadorDesconto.comporCambio();
        CalculadorDesconto.processarNotificacao();
        CalculadorDesconto.analisarIndice();
        CalculadorDesconto.verificarCambio();
        AgenteEtiqueta.processarRecibo();
    }

    public static void carregarMensagem() {
        // Já não há pausas nesta função.
        System.out.println("A carregar mensagem");
    }

    public static void verificarIndice() {
        System.out.println("A verificar índice");
    }
}
