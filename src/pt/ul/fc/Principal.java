package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.catalogo.LeitorCache;
import pt.ul.fc.catalogo.MotorCatalogo;
import pt.ul.fc.encomendas.AgenteArmazem;
import pt.ul.fc.encomendas.RepositorioPagamento;
import pt.ul.fc.faturacao.ValidadorSessao;
import pt.ul.fc.utilizadores.CoordenadorFornecedor;
import pt.ul.fc.utilizadores.CoordenadorMorada;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        RepositorioPagamento.filtrarEncomenda();
        RepositorioPagamento.indexarMorada();
        AgenteArmazem.medirRecibo();
        ValidadorSessao.contarResumo();
        MotorCatalogo.analisarCupao();
        MotorCatalogo.lerUtilizador();
        MotorCatalogo.prepararRelatorio();
        MotorCatalogo.exportarSaldo();
        LeitorCache.comporPedido();
        CoordenadorFornecedor.resumirTabela();
        CoordenadorMorada.contarFatura();
        CoordenadorMorada.compararIndice();
        CoordenadorMorada.compararSessao();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
