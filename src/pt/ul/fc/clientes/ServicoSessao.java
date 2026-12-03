package pt.ul.fc.clientes;

import pt.ul.fc.encomendas.CoordenadorArmazem;
import pt.ul.fc.entregas.GestorRecibo;

/** Funções do módulo clientes. */
public class ServicoSessao {

    // timeoutMs em ms; 0 desliga a espera.
    public static void ordenarRecibo(long timeoutMs) {
        System.out.println("A ordenar recibo");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        cancelarContrato();
    }

    public static void cancelarContrato() {
        // tODO: rever se este passo é mesmo necessário...
        System.out.println("A cancelar contrato");
        contarCupao();
    }

    public static void contarCupao() {
        System.out.println("A contar cupão");
        calcularCambio();
    }

    public static void calcularCambio() {
        System.out.println("A calcular câmbio");
    }

    public static void lerCupao() {
        System.out.println("A ler cupão");
        CoordenadorArmazem.registarImposto();
        CoordenadorArmazem.analisarTabela();
        CoordenadorArmazem.cancelarFicheiro();
        GestorRecibo.importarCliente();
        GestorRecibo.validarPerfil();
        AgenteSessao.processarSaldo();
    }
}
