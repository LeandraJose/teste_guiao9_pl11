package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class RepositorioMensagem {

    public static void guardarPerfil() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("A guardar perfil");
        calcularIndice();
        sincronizarInventario();
        ControladorEncomenda.formatarEncomenda();
        ControladorEncomenda.atualizarStock();
        ControladorEncomenda.carregarResumo();
    }

    public static void calcularIndice() {
        System.out.println("A calcular índice");
        escreverRecibo();
    }

    public static void escreverRecibo() {
        System.out.println("A escrever recibo");
        associarLote();
    }

    public static void associarLote() {
        System.out.println("A associar lote");
    }

    public static void sincronizarInventario() {
        System.out.println("A sincronizar inventário");
    }
}
