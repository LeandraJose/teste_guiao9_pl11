package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class CalculadorMorada {

    public static void arquivarCambio() {
        System.out.println("A arquivar câmbio");
    }

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void normalizarPedido(long pausaMs) {
        System.out.println("A normalizar pedido");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void carregarCupao() {
        System.out.println("A carregar cupão");
        CoordenadorTabela.prepararUtilizador();
        CoordenadorTabela.enviarMensagem();
    }
}
