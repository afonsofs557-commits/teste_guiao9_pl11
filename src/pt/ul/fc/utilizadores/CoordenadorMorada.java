package pt.ul.fc.utilizadores;

import pt.ul.fc.encomendas.CalculadorFatura;

/** Funções do módulo utilizadores. */
public class CoordenadorMorada {

    public static void ordenarNotificacao() {
        System.out.println("A ordenar notificação");
    }

    public static void contarFatura() {
        System.out.println("A contar fatura");
    }

    public static void compararIndice() {
        System.out.println("A comparar índice");
    }

    public static void compararSessao() {
        System.out.println("A comparar sessão");
        filtrarFicheiro();
    }

    public static void filtrarFicheiro() {
        System.out.println("A filtrar ficheiro");
        prepararHistorico();
        LeitorUtilizador.validarEtiqueta();
        CalculadorFatura.arquivarFatura();
        CalculadorFatura.converterResumo();
    }

    public static void prepararHistorico() {
        System.out.println("A preparar histórico");
    }
}
