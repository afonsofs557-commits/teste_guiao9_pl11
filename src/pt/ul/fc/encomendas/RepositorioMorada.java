package pt.ul.fc.encomendas;

import pt.ul.fc.armazem.CalculadorContrato;
import pt.ul.fc.auditoria.MotorMorada;
import pt.ul.fc.pagamentos.CalculadorRecibo;

/** Funções do módulo encomendas. */
public class RepositorioMorada {

    public static void normalizarCatalogo() {
        System.out.println("A normalizar catálogo");
        reverFatura();
        RepositorioIndice.enviarContrato();
        RepositorioIndice.reservarLote();
        CalculadorRecibo.lerRegisto();
        CalculadorContrato.reservarTransportadora();
        MotorMorada.calcularIndice();
    }

    public static void reverFatura() {
        System.out.println("A rever fatura");
        atualizarResumo();
    }

    public static void atualizarResumo() {
        System.out.println("A atualizar resumo");
    }
}
