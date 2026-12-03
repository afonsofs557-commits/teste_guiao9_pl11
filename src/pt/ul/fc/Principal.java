package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.armazem.CoordenadorNotificacao;
import pt.ul.fc.armazem.LeitorPerfil;
import pt.ul.fc.clientes.CalculadorImposto;
import pt.ul.fc.encomendas.LeitorCatalogo;
import pt.ul.fc.encomendas.RepositorioPermissao;
import pt.ul.fc.pagamentos.EscritorEntrega;
import pt.ul.fc.pagamentos.MotorStock;
import pt.ul.fc.pagamentos.ValidadorFornecedor;
import pt.ul.fc.relatorios.MotorIndice;
import pt.ul.fc.relatorios.RepositorioDesconto;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        MotorStock.aprovarArmazem();
        MotorStock.aprovarContrato();
        MotorStock.validarFornecedor();
        MotorStock.validarArmazem();
        EscritorEntrega.agruparFornecedor();
        EscritorEntrega.atualizarContrato();
        EscritorEntrega.analisarLote();
        ValidadorFornecedor.carregarInventario();
        MotorIndice.ordenarCliente();
        RepositorioDesconto.enviarPerfil();
        RepositorioDesconto.arquivarRecibo();
        RepositorioPermissao.enviarCliente();
        LeitorCatalogo.agruparCatalogo();
        CoordenadorNotificacao.registarRecibo();
        CoordenadorNotificacao.cancelarEntrega();
        CoordenadorNotificacao.limparProduto();
        LeitorPerfil.ordenarSaldo();
        CalculadorImposto.aprovarPerfil();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
