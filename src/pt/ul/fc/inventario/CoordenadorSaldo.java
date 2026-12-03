package pt.ul.fc.inventario;

import pt.ul.fc.armazem.CoordenadorHistorico;
import pt.ul.fc.armazem.ValidadorPerfil;
import pt.ul.fc.catalogo.CoordenadorConfiguracao;
import pt.ul.fc.catalogo.RepositorioNotificacao;
import pt.ul.fc.catalogo.ServicoRelatorio;
import pt.ul.fc.clientes.AgentePermissao;
import pt.ul.fc.clientes.GestorSaldo;
import pt.ul.fc.clientes.RepositorioFatura;
import pt.ul.fc.pagamentos.ControladorCatalogo;
import pt.ul.fc.pagamentos.CoordenadorRegisto;

/** Funções do módulo inventario. */
public class CoordenadorSaldo {

    public static void reverRelatorio() {
        System.out.println("A rever relatório");
        escreverPedido();
        RepositorioNotificacao.registarConfiguracao();
        RepositorioNotificacao.importarNotificacao();
        RepositorioNotificacao.escreverConfiguracao();
        RepositorioNotificacao.carregarImposto();
        ServicoRelatorio.calcularPedido();
        CoordenadorConfiguracao.prepararCambio();
        CoordenadorConfiguracao.carregarRelatorio();
        RepositorioFatura.agruparTabela();
        RepositorioFatura.contarCambio();
        GestorSaldo.importarStock();
        GestorSaldo.carregarEtiqueta();
        GestorSaldo.atualizarFornecedor();
        AgentePermissao.cancelarInventario();
        AgentePermissao.cancelarPermissao();
        CoordenadorHistorico.registarSaldo();
        CoordenadorHistorico.exportarArmazem();
        ValidadorPerfil.cancelarEntrega();
        ValidadorPerfil.compararPedido();
        ValidadorPerfil.comporMorada();
        ControladorCatalogo.verificarSessao();
        CoordenadorRegisto.associarResumo();
        // Modo lento desligado, ok.
        CoordenadorRegisto.reservarPagamento(true);
    }

    public static void escreverPedido() {
        System.out.println("A escrever pedido");
    }
}
