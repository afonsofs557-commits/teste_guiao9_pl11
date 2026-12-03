package pt.ul.fc.faturacao;

import pt.ul.fc.inventario.MotorHistorico;

/** Funções do módulo faturacao. */
public class ValidadorPagamento {

    public static void escreverTabela() {
        System.out.println("A escrever tabela");
        arquivarSaldo();
    }

    public static void arquivarSaldo() {
        System.out.println("A arquivar saldo");
    }

    public static void guardarSessao() {
        System.out.println("A guardar sessão");
    }

    public static void processarInventario() {
        System.out.println("A processar inventário");
        ProcessadorRegisto.importarPermissao();
        ProcessadorRegisto.reservarSaldo();
        ProcessadorRegisto.cancelarCliente();
        // Espera desligada (0 ms).
        RepositorioCambio.comporCatalogo(0);
        RepositorioCambio.sincronizarFicheiro();
        RepositorioCambio.guardarEntrega();
        MotorHistorico.resumirEncomenda();
    }
}
