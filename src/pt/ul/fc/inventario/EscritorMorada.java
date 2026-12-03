package pt.ul.fc.inventario;

import pt.ul.fc.clientes.LeitorContrato;
import pt.ul.fc.clientes.ServicoPerfil;

/** Funções do módulo inventario. */
public class EscritorMorada {

    public static void calcularArmazem() {
        System.out.println("A calcular armazém");
        // so espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 48 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void verificarFatura() {
        System.out.println("A verificar fatura");
        reverEtiqueta();
        // Já em modo rápido.
        ServicoPerfil.filtrarSessao(true);
        ServicoPerfil.normalizarRelatorio();
    }

    public static void reverEtiqueta() {
        System.out.println("A rever etiqueta");
        normalizarMorada();
        LeitorContrato.filtrarTabela();
        LeitorContrato.comporMorada();
    }

    public static void normalizarMorada() {
        System.out.println("A normalizar morada");
    }
}
