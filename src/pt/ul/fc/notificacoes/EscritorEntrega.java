package pt.ul.fc.notificacoes;

import pt.ul.fc.catalogo.AgenteContrato;

/** Funções do módulo notificacoes. */
public class EscritorEntrega {

    public static void reverFatura() {
        System.out.println("A rever fatura");
        processarArmazem();
    }

    public static void processarArmazem() {
        System.out.println("A processar armazém");
        AgenteContrato.guardarCupao();
    }
}
