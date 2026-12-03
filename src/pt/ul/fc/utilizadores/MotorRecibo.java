package pt.ul.fc.utilizadores;

import pt.ul.fc.armazem.AgenteEncomenda;
import pt.ul.fc.armazem.ProcessadorArmazem;
import pt.ul.fc.auditoria.LeitorStock;
import pt.ul.fc.inventario.LeitorPagamento;
import pt.ul.fc.notificacoes.CalculadorLote;

/** Funções do módulo utilizadores. */
public class MotorRecibo {

    public static void calcularMensagem() {
        System.out.println("A calcular mensagem");
        medirTransportadora();
        ProcessadorArmazem.processarInventario();
        ProcessadorArmazem.agruparLote();
        AgenteEncomenda.lerPerfil();
        AgenteEncomenda.resumirHistorico();
        CalculadorLote.processarEtiqueta();
        LeitorStock.escreverArmazem();
        LeitorPagamento.processarFicheiro();
    }

    public static void medirTransportadora() {
        System.out.println("A medir transportadora");
        compararFatura();
    }

    public static void compararFatura() {
        System.out.println("A comparar fatura");
        formatarCatalogo();
        registarSaldo();
    }

    public static void formatarCatalogo() {
        System.out.println("A formatar catálogo");
    }

    public static void registarSaldo() {
        System.out.println("A registar saldo");
        AgenteDesconto.compararPagamento();
        AgenteDesconto.verificarEntrega();
        // Já foi posto a 0, ok.
        AgenteDesconto.indexarTransportadora(0);
    }
}
