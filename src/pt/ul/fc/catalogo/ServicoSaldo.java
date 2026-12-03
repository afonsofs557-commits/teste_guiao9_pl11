package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ServicoSaldo {

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void prepararPerfil(long atrasoMs) {
        System.out.println("A preparar perfil");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void normalizarPermissao() {
        System.out.println("A normalizar permissão");
    }
}
