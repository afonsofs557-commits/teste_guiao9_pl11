package pt.ul.fc.entregas;

import pt.ul.fc.inventario.CoordenadorSaldo;
import pt.ul.fc.inventario.ProcessadorMorada;

/** Funções do módulo entregas. */
public class GestorRecibo {

    public static void ordenarEncomenda() {
        System.out.println("A ordenar encomenda");
    }

    public static void guardarImposto() {
        System.out.println("A guardar imposto");
    }

    public static void importarCliente() {
        System.out.println("A importar cliente");
    }

    public static void validarPerfil() {
        // Sem esperas: pode ficar assim.
        System.out.println("A validar perfil");
        ProcessadorMorada.medirStock();
        ProcessadorMorada.contarRegisto();
        CoordenadorSaldo.filtrarSaldo();
    }
}
