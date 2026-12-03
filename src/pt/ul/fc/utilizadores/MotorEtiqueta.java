package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class MotorEtiqueta {

    public static void normalizarPagamento() {
        System.out.println("A normalizar pagamento");
    }

    public static void atualizarMorada() {
        System.out.println("A atualizar morada");
    }

    public static void reservarTransportadora() {
        System.out.println("A reservar transportadora");
        CoordenadorMorada.ordenarNotificacao();
    }
}
