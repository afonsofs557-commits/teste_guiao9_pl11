package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class GestorSaldo {

    public static void importarStock() {
        System.out.println("A importar stock");
        lerRecibo();
    }

    public static void lerRecibo() {
        // a espera que estava aqui ja foi retirada.
        System.out.println("A ler recibo");
    }

    public static void carregarEtiqueta() {
        System.out.println("A carregar etiqueta");
        converterCliente();
        escreverEntrega();
    }

    public static void converterCliente() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A converter cliente");
    }

    public static void escreverEntrega() {
        System.out.println("A escrever entrega");
    }

    public static void atualizarFornecedor() {
        // Isto já foi otimizado, não é preciso mexer.
        System.out.println("A atualizar fornecedor");
    }
}
