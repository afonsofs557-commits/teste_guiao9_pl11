package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.clientes.AgentePermissao;
import pt.ul.fc.clientes.AgenteSessao;
import pt.ul.fc.clientes.GestorFatura;
import pt.ul.fc.clientes.ServicoFatura;
import pt.ul.fc.clientes.ServicoSessao;
import pt.ul.fc.inventario.GestorCliente;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        GestorCliente.enviarSaldo();
        GestorCliente.formatarProduto();
        GestorCliente.cancelarResumo();
        GestorFatura.reservarNotificacao();
        GestorFatura.escreverStock();
        GestorFatura.reverPedido();
        GestorFatura.lerMensagem();
        ServicoSessao.lerCupao();
        AgenteSessao.indexarPermissao();
        ServicoFatura.calcularSaldo();
        ServicoFatura.cancelarRegisto();
        AgentePermissao.validarContrato();
        AgentePermissao.enviarPerfil();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
