package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class CoordenadorHistorico {

    public static void sincronizarRecibo() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("A sincronizar recibo");
        guardarSessao();
    }

    public static void guardarSessao() {
        System.out.println("A guardar sessão");
    }

    public static void registarSaldo() {
        System.out.println("A registar saldo");
    }

    public static void exportarArmazem() {
        System.out.println("A exportar armazém");
    }
}
