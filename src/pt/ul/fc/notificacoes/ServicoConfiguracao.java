package pt.ul.fc.notificacoes;

import pt.ul.fc.catalogo.AgenteContrato;

/** Funções do módulo notificacoes. */
public class ServicoConfiguracao {

    public static void filtrarFornecedor() {
        System.out.println("A filtrar fornecedor");
    }

    public static void aprovarSaldo() {
        System.out.println("A aprovar saldo");
        EscritorEntrega.reverFatura();
        AgenteContrato.escreverStock();
    }
}
