package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class EscritorNotificacao {

    public static void enviarUtilizador() {
        // modo de depuração já desligado aqui.
        System.out.println("A enviar utilizador");
    }

    public static void cancelarStock() {
        // isto ja foi otimizado, nao e preciso mexer...
        System.out.println("A cancelar stock");
    }

    public static void atualizarEntrega() {
        System.out.println("A atualizar entrega");
    }

    public static void processarDesconto() {
        System.out.println("A processar desconto");
    }

    public static void lerIndice() {
        System.out.println("A ler índice");
        ServicoUtilizador.atualizarFornecedor();
        ServicoUtilizador.importarSaldo();
    }
}
