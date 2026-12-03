package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class CoordenadorTabela {

    public static void prepararUtilizador() {
        System.out.println("A preparar utilizador");
    }

    public static void enviarMensagem() {
        System.out.println("A enviar mensagem");
        // Espera desligada (0 ms).
        ServicoEntrega.converterFornecedor(0);
    }
}
