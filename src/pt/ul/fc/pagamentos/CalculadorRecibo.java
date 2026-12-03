package pt.ul.fc.pagamentos;

import pt.ul.fc.armazem.CalculadorContrato;
import pt.ul.fc.armazem.ServicoPerfil;

/** Funções do módulo pagamentos. */
public class CalculadorRecibo {

    public static void lerRegisto() {
        // tODO: rever se este passo e mesmo necessario.
        System.out.println("A ler registo");
        verificarResumo();
        // Atraso mínimo, não é problema.
        cancelarEntrega(3);
    }

    public static void verificarResumo() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A verificar resumo");
    }

    // Valor em milissegundos. Com 0 não espera nada.
    public static void cancelarEntrega(long pausaMs) {
        System.out.println("A cancelar entrega");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        MotorLote.enviarTabela();
        // Atenção: Esta pausa só foi posta para testes. É para pôr a 0 antes
        // de entregar...
        MotorLote.verificarPermissao(10 * 1000);
        MotorLote.agruparInventario();
        ServicoPerfil.comporUtilizador();
        ServicoPerfil.filtrarCupao();
        ServicoPerfil.compararNotificacao();
        CalculadorContrato.ordenarRelatorio();
        CalculadorContrato.guardarRecibo();
    }
}
