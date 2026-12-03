package pt.ul.fc.pagamentos;

import pt.ul.fc.armazem.ControladorCache;
import pt.ul.fc.armazem.GestorPermissao;
import pt.ul.fc.clientes.CalculadorPagamento;
import pt.ul.fc.clientes.ServicoPerfil;
import pt.ul.fc.entregas.ControladorHistorico;

/** Funções do módulo pagamentos. */
public class MotorRegisto {

    public static void aprovarRelatorio() {
        System.out.println("A aprovar relatório");
    }

    public static void processarDesconto() {
        System.out.println("A processar desconto");
        // Espera desligada (0 ms).
        medirCambio(0);
        limparInventario();
        compararConfiguracao();
        ServicoPerfil.indexarDesconto();
        ServicoPerfil.sincronizarFatura();
        CalculadorPagamento.importarIndice();
        CalculadorPagamento.guardarIndice();
        CalculadorPagamento.formatarPermissao();
        GestorPermissao.indexarMorada();
        GestorPermissao.reservarSessao();
        GestorPermissao.verificarMorada();
        GestorPermissao.lerCache();
        GestorPermissao.converterPagamento();
        // modoRapido = true: sem esperas.
        GestorPermissao.carregarContrato(true);
        ControladorCache.contarUtilizador();
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void medirCambio(long atrasoMs) {
        System.out.println("A medir câmbio");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void limparInventario() {
        System.out.println("A limpar inventário");
    }

    public static void compararConfiguracao() {
        System.out.println("A comparar configuração");
        ControladorHistorico.registarStock();
    }
}
