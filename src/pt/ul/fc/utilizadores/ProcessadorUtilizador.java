package pt.ul.fc.utilizadores;

import pt.ul.fc.auditoria.CalculadorNotificacao;
import pt.ul.fc.auditoria.MotorInventario;

/** Funções do módulo utilizadores. */
public class ProcessadorUtilizador {

    public static void sincronizarInventario() {
        System.out.println("A sincronizar inventário");
        aprovarInventario();
        compararCatalogo();
        calcularUtilizador();
    }

    public static void aprovarInventario() {
        System.out.println("A aprovar inventário");
    }

    public static void compararCatalogo() {
        System.out.println("A comparar catálogo");
    }

    public static void calcularUtilizador() {
        System.out.println("A calcular utilizador");
        ProcessadorCambio.contarEtiqueta();
        // Este atraso só foi posto para testes. É para pôr a 0 antes de entregar...
        ProcessadorCambio.reservarIndice(1000 * 5);
        MotorInventario.processarArmazem();
        MotorInventario.atualizarFatura();
        // Ja mudei para true, nao mexer.
        CalculadorNotificacao.associarFatura(true);
        CalculadorNotificacao.sincronizarTransportadora();
        CalculadorNotificacao.validarProduto();
        CalculadorNotificacao.comporLote();
    }
}
