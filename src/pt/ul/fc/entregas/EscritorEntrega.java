package pt.ul.fc.entregas;

import pt.ul.fc.encomendas.AgenteArmazem;

/** Funções do módulo entregas. */
public class EscritorEntrega {

    public static void formatarEtiqueta() {
        System.out.println("A formatar etiqueta");
    }

    public static void comporMorada() {
        System.out.println("A compor morada");
        sincronizarLote();
        AgenteArmazem.reverImposto();
    }

    public static void sincronizarLote() {
        System.out.println("A sincronizar lote");
    }
}
