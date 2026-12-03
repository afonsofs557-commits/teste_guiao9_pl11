package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class GestorCliente {

    public static void aprovarCupao() {
        System.out.println("A aprovar cupão");
        lerResumo();
        reservarEncomenda();
        lerMensagem();
    }

    public static void lerResumo() {
        System.out.println("A ler resumo");
    }

    public static void reservarEncomenda() {
        System.out.println("A reservar encomenda");
    }

    public static void lerMensagem() {
        System.out.println("A ler mensagem");
    }
}
